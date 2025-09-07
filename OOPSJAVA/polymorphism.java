package OOPSJAVA;

class calculete { // this line is overloaded method
    int add(int n) {
        return n;
    }

    int add(int n, int m) {
        return n + m;
    }
}

class Mac extends calculete { // THIS  line override mean class extends 
    double add(double v) {
        return v;
    }
}

public class polymorphism {
    public static void main(String[] args) {
        calculete cal = new Mac(); // this is also 
       // Mac book = new Mac(); // this line is important  

        int ri = cal.add(4);
        int rr = cal.add(5, 6);

        System.out.println(ri);
        System.out.println(rr);

        double bb = cal.add(5);

        System.out.println(bb);

    }
}
