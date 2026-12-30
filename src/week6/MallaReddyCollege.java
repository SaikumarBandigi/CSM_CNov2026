package week6;

class HOD {
    void event() {
        System.out.println("No Event");
    }
}

class Principal extends HOD {
    void event() {
        System.out.println("Event Granted");
    }
}

public class MallaReddyCollege {
    public static void main(String[] args) {

        HOD obj = new Principal();
        obj.event();

    }
}
