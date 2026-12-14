import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

/** Membandingkan waktu eksekusi Array dan ArrayList dengan System.nanoTime(). */
public class Comparison {

    private static final int WARMUP = 2000;  // pemanasan agar JIT compiler sudah bekerja
    private static final int RUNS = 1001;    // jumlah pengukuran; diambil median
    private static int sink;                 // menampung hasil agar operasi tidak dibuang JIT

    /** Median waktu satu operasi dalam milidetik. */
    private static double measure(IntSupplier op) {
        for (int i = 0; i < WARMUP; i++) sink += op.getAsInt();
        long[] times = new long[RUNS];
        for (int i = 0; i < RUNS; i++) {
            long start = System.nanoTime();
            sink += op.getAsInt();
            times[i] = System.nanoTime() - start;
        }
        Arrays.sort(times);
        return times[RUNS / 2] / 1_000_000.0;
    }

    /** Jumlah byte yang dialokasikan oleh thread ini sejauh ini (lebih stabil daripada membaca heap). */
    @SuppressWarnings("deprecation")   // getId() dipakai agar jalan di Java 8 ke atas
    private static long allocatedBytes() {
        com.sun.management.ThreadMXBean bean =
            (com.sun.management.ThreadMXBean) java.lang.management.ManagementFactory.getThreadMXBean();
        return bean.getThreadAllocatedBytes(Thread.currentThread().getId());
    }

    /** Byte yang dialokasikan untuk membangun sebuah struktur data, dalam KB. */
    private static double measureMemoryKb(Supplier<Object> builder) {
        builder.get();                           // pemanasan
        long before = allocatedBytes();
        Object kept = builder.get();
        long after = allocatedBytes();
        sink += kept.hashCode() & 1;
        return (after - before) / 1024.0;
    }

    /** Mencetak satu baris tabel hasil: nama operasi, nilai Array, dan nilai ArrayList. */
    private static void row(String name, double array, double list) {
        System.out.printf("| %-28s | %12.6f | %14.6f |%n", name, array, list);
    }

    /** Menjalankan seluruh pengujian untuk data berukuran n dan mencetak tabel. */
    public static void run(int n) {
        Random random = new Random(42);      // seed tetap agar data uji sama
        int[] array = new int[n];
        for (int i = 0; i < n; i++) array[i] = random.nextInt(n * 10);
        ArrayList<Integer> list = new ArrayList<>();
        for (int v : array) list.add(v);

        int[] sortedArray = ArrayOperations.sort(array);
        ArrayList<Integer> sortedList = new ArrayList<>(list);
        ArrayListOperations.sort(sortedList);

        int target = array[n - 1];           // elemen terakhir
        int middle = n / 2;
        int victim = array[middle];

        String line = "+------------------------------+--------------+----------------+";
        System.out.println("\nUkuran data: " + n + " elemen (waktu dalam ms)");
        System.out.println(line);
        System.out.printf("| %-28s | %12s | %14s |%n", "Operasi", "Array", "ArrayList");
        System.out.println(line);

        row("Traversal (jumlahkan)",
            measure(() -> { int s = 0; for (int v : array) s += v; return s; }),
            measure(() -> { int s = 0; for (int v : list) s += v; return s; }));
        row("Akses indeks tengah",
            measure(() -> array[middle]),
            measure(() -> list.get(middle)));
        row("Linear search",
            measure(() -> ArrayOperations.linearSearch(array, target)),
            measure(() -> ArrayListOperations.search(list, target)));
        row("Binary search",
            measure(() -> ArrayOperations.binarySearch(sortedArray, target)),
            measure(() -> ArrayListOperations.binarySearch(sortedList, target)));
        // Sisip dan hapus: keduanya bekerja pada salinan baru agar adil (waktu salin ikut terukur)
        // Tambah di akhir: Array harus membuat array baru (ukuran tetap), ArrayList memakai add()
        row("Salin + tambah di akhir",
            measure(() -> ArrayOperations.insert(array.clone(), n, 25).length),
            measure(() -> {
                ArrayList<Integer> copy = new ArrayList<>(list);
                ArrayListOperations.add(copy, 25);
                return copy.size();
            }));
        row("Salin + sisip di tengah",
            measure(() -> ArrayOperations.insert(array.clone(), middle, 25).length),
            measure(() -> {
                ArrayList<Integer> copy = new ArrayList<>(list);
                ArrayListOperations.insert(copy, middle, 25);
                return copy.size();
            }));
        row("Salin + hapus nilai tengah",
            measure(() -> ArrayOperations.delete(array.clone(), victim).length),
            measure(() -> {
                ArrayList<Integer> copy = new ArrayList<>(list);
                ArrayListOperations.remove(copy, victim);
                return copy.size();
            }));
        row("Salin + pengurutan",
            measure(() -> ArrayOperations.sort(array)[0]),
            measure(() -> {
                ArrayList<Integer> copy = new ArrayList<>(list);
                ArrayListOperations.sort(copy);
                return copy.get(0);
            }));
        System.out.println(line);

        // Pengukuran memori: byte yang dialokasikan untuk membangun struktur dari data yang sama
        double memArray = measureMemoryKb(() -> Arrays.copyOf(array, n));
        double memList = measureMemoryKb(() -> {
            ArrayList<Integer> built = new ArrayList<>(n);   // kapasitas pas, tanpa array sisa
            for (int v : array) built.add(v);                // tiap nilai dibungkus objek Integer
            return built;
        });
        System.out.println("Memori untuk menyimpan " + n + " elemen (KB)");
        System.out.println(line);
        row("Memori struktur data (KB)", memArray, memList);
        System.out.println(line);
    }
}
