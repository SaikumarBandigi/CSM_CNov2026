package week4;

class Tiger {
    void eat() {
        System.out.println("simple eating");
    }

    void eat(String chicken) {
        System.out.println(chicken);
    }

    void eat(int tatawaterplus) {
        System.out.println(tatawaterplus);
    }
}

public class AnimalEx {
    public static void main(String[] args) {

        Tiger obj = new Tiger();
        obj.eat();
        obj.eat("sneha chicken");
        obj.eat(10);

    }
}
