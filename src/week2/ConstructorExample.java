package week2;

class Bank {
    int amount;

    void deposit(int amount) {
        this.amount = amount;
    }

    void bankbalance() {
        System.out.println(amount);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {

        Bank obj = new Bank();

        obj.deposit(1000);
        obj.bankbalance();

    }
}
