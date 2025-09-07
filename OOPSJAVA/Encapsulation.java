package OOPSJAVA;

class Bank {
    private int accountnum;
    private String name;

    // public void bank(int num, String n) {
    // this.accountnum = num;
    // this.name = n;
    // }

    public int getaccountnum() {
        return accountnum;
    }

    public void setaccountnum(int accountnum) {
        this.accountnum = accountnum;
    }

    public String getname() {
        return name;
    }

    public void setname(String name) {
        this.name = name;
    }

}

public class Encapsulation {
    public static void main(String[] args) {
        Bank ba = new Bank();
        ba.setaccountnum(62516973);
        ba.setname("vinodh");
        System.out.println(ba.getaccountnum());
        System.out.println(ba.getname());
    }
}
