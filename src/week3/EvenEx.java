package week3;

public class EvenEx {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        for (int num : arr) {
            if (num % 2 == 0) {
                System.out.println(num);
            }
        }


    }
}
