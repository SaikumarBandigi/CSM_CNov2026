package week4;

import javax.net.ssl.HandshakeCompletedEvent;

class HarshaDad {
    int height() {
        return 6;
    }
}

class Harsha extends HarshaDad {
    int height() {
        return 511;
    }
}

public class InheritanceEx {
    public static void main(String[] args) {

        Harsha obj = new Harsha();
        System.out.println(obj.height());

    }
}
/*
Inheritance
acquiring properties & methods from 1 class to
another class

total 5

Single
Multi Level
Hierarchial

java doesnt support Multiple & Hybrid
 */