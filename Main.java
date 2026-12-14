import java.util.ArrayList;
import java.util.Arrays;

/** Program utama: demonstrasi operasi lalu perbandingan kinerja. */
public class Main {

    /** Mengubah hasil pencarian (indeks atau -1) menjadi kalimat yang mudah dibaca. */
    private static String found(int index) {
        return index >= 0 ? "Ditemukan di indeks " + index : "Tidak ditemukan";
    }

    /** Titik awal program: demonstrasi operasi pada Array dan ArrayList, lalu tabel perbandingan kinerja. */
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50};
        ArrayList<Integer> list = new ArrayList<>();
        for (int v : array) ArrayListOperations.add(list, v);

        System.out.println("Array Traversal: " + ArrayOperations.traverse(array));
        System.out.println("ArrayList Traversal: " + ArrayListOperations.traverse(list));

        System.out.println("\nPencarian 30 dalam Array (linear): " + found(ArrayOperations.linearSearch(array, 30)));
        System.out.println("Pencarian 30 dalam Array (binary): " + found(ArrayOperations.binarySearch(array, 30)));
        System.out.println("Pencarian 30 dalam ArrayList: " + found(ArrayListOperations.search(list, 30)));

        array = ArrayOperations.insert(array, 2, 25);
        ArrayListOperations.insert(list, 2, 25);
        System.out.println("\nArray setelah penyisipan elemen 25: " + ArrayOperations.traverse(array));
        System.out.println("ArrayList setelah penyisipan elemen 25: " + ArrayListOperations.traverse(list));

        array = ArrayOperations.delete(array, 40);
        ArrayListOperations.remove(list, 40);
        System.out.println("\nArray setelah penghapusan elemen 40: " + ArrayOperations.traverse(array));
        System.out.println("ArrayList setelah penghapusan elemen 40: " + ArrayListOperations.traverse(list));

        ArrayListOperations.add(list, 5);
        System.out.println("\nArrayList setelah menambah 5: " + list);
        ArrayListOperations.sort(list);
        System.out.println("ArrayList setelah diurutkan: " + list);

        for (int n : new int[] {1000, 10000, 100000}) Comparison.run(n);
    }
}
