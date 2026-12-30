package week1.opertors;

public class Example1 {
    public static void main(String[] args) {

        mathh obj = new mathh();
        int result = obj.add(10, 20); // 30
        System.out.println(result);

    }
}

class mathh {

    int add(int a, int b) {
        return a + b;
    }

}