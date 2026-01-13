package labfinal;

public class reverseArray {
    public static void reverse(float[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            float temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        float[] data = {5.8f, 2.6f, 9.0f, 3.4f, 7.1f};
        reverse(data);
        for (float num : data) {
            System.out.print(num + " ");
        }
    }
}