package week4;

class Employee {

    int eid;
    String ename;

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public int getEid() {
        return eid;
    }

    public Employee(int eid, String ename) {
        this.eid = eid;
        this.ename = ename;
    }
}

public class EncapsulationEx2 {
    public static void main(String[] args) {

        Employee obj = new Employee(101, "ias");

        obj.setEname("sai");

        System.out.println(obj.getEname());


    }
}
