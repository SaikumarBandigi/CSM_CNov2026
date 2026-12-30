package week6;

class NithyaFather {
    void laddu() {
        System.out.println("NithyaFather won");
    }
}

class Nithya extends NithyaFather {
    void laddu() {
        System.out.println("Nithya won");
    }

    void jumka() {
        System.out.println("lakme jumka");
    }
}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {

//        NithyaFather obj1 = new NithyaFather();
        Nithya obj2 = new Nithya();

        NithyaFather obj = new Nithya();
        obj.laddu();

    }
}
/*
  NithyaFather obj = new Nithya();
  Reference           actual Object
 */