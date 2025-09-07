package OOPSJAVA;
// /* Single 

//  * Multiple

//  * multilevel
//  * Hierarchical
//  * Hybrid
//  * 
//  *   This are Inheritance  
//  */
// this is pranent class  
class Employee {
    void salary() {
        System.out.println(4500000);
    }

    void Name() {
        System.out.println("vinodh");
    }

    void addrs() {
        System.out.println("Nagari");
    }
}
// void is imporant

// Sub class (child) - inherits from Employee
    class Card extends Employee {
        void Bonus() {
            System.out.println(805054);
        }

        void doublebonus() {
            System.out.println(43643469);
        }
    }

public class Inhertance {
    public static void main(String[] args) {
        Card nu = new Card() ;

        nu.Name();
        nu.Bonus();
        nu.salary();
        nu.addrs();
        nu.doublebonus();
    }
}
