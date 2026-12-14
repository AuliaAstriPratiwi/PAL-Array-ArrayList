import java.util.Arrays;

/** Operasi dasar pada array int. Array berukuran tetap, jadi sisip/hapus menghasilkan array baru. */
public class ArrayOperations {

    /** Traversal: mengunjungi setiap elemen dan menyusunnya menjadi teks. O(n) */
    public static String traverse(int[] data) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < data.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(data[i]);
        }
        return sb.append("]").toString();
    }

    /** Linear search: memeriksa satu per satu. Mengembalikan indeks atau -1. O(n) */
    public static int linearSearch(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) return i;
        }
        return -1;
    }

    /** Binary search: membagi dua rentang pencarian. Data HARUS terurut. O(log n) */
    public static int binarySearch(int[] data, int target) {
        int low = 0, high = data.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (data[mid] == target) return mid;
            if (data[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    /** Menyisipkan value pada posisi index (0..length). O(n) */
    public static int[] insert(int[] data, int index, int value) {
        if (index < 0 || index > data.length) {
            throw new IndexOutOfBoundsException("Indeks tidak valid: " + index);
        }
        int[] result = new int[data.length + 1];
        System.arraycopy(data, 0, result, 0, index);
        result[index] = value;
        System.arraycopy(data, index, result, index + 1, data.length - index);
        return result;
    }

    /** Menghapus kemunculan pertama value. Jika tidak ada, array asli dikembalikan. O(n) */
    public static int[] delete(int[] data, int value) {
        int index = linearSearch(data, value);
        if (index == -1) return data;
        int[] result = new int[data.length - 1];
        System.arraycopy(data, 0, result, 0, index);
        System.arraycopy(data, index + 1, result, index, data.length - index - 1);
        return result;
    }

    /** Mengembalikan salinan array yang sudah terurut. O(n log n) */
    public static int[] sort(int[] data) {
        int[] result = data.clone();
        Arrays.sort(result);
        return result;
    }
}
