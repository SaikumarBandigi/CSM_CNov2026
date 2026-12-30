package week5;

class Child {

    String eat() {
        return "simple eating";
    }

    String eat(String biscuit) {
        return biscuit;
    }

}

public class CompiletimeExample {
    public static void main(String[] args) {

        Child obj = new Child();

        String res1 = obj.eat();
        String res2= obj.eat("Parle G");

        System.out.println(res1);
        System.out.println(res2);

    }
}
