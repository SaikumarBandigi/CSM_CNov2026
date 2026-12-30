package week7;

abstract class Santhosh {
    abstract void helicoptershot();
}

class Dhoni extends Santhosh {
    @Override
    void helicoptershot() {
        System.out.println("i know helicoptershot");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {

        Santhosh obj=new Dhoni();
        obj.helicoptershot();

    }
}
/*
Abstraction - 2 types

abstract class
interface

hiding implementation,showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
 */