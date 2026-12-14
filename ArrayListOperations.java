import java.util.ArrayList;
import java.util.Collections;

/** Operasi dasar pada ArrayList. Ukurannya dinamis, elemen disimpan sebagai objek Integer. */
public class ArrayListOperations {

    /** Traversal: ArrayList sudah menyediakan toString(). O(n) */
    public static String traverse(ArrayList<Integer> list) {
        return list.toString();
    }

    /** Menambahkan elemen di akhir. O(1) amortized */
    public static void add(ArrayList<Integer> list, int value) {
        list.add(value);
    }

    /** Menyisipkan elemen pada posisi index; elemen sesudahnya digeser. O(n) */
    public static void insert(ArrayList<Integer> list, int index, int value) {
        list.add(index, value);
    }

    /** Menghapus kemunculan pertama value (bukan berdasarkan indeks). O(n) */
    public static boolean remove(ArrayList<Integer> list, int value) {
        return list.remove(Integer.valueOf(value));
    }

    /** Pencarian linear dengan indexOf. Mengembalikan indeks atau -1. O(n) */
    public static int search(ArrayList<Integer> list, int target) {
        return list.indexOf(target);
    }

    /** Binary search pada list yang sudah terurut. O(log n) */
    public static int binarySearch(ArrayList<Integer> list, int target) {
        int index = Collections.binarySearch(list, target);
        return index >= 0 ? index : -1;
    }

    /** Mengurutkan list secara menaik. O(n log n) */
    public static void sort(ArrayList<Integer> list) {
        Collections.sort(list);
    }
}
