package OOPSJAVA;

abstract class vehical {
    abstract void colour();

    abstract void model();

    void starengine(){
        System.out.println("Start engine");
    }

}

class Bike extends vehical{
    void colour(){
        System.out.println("Blue");
    }
    void model(){
        System.out.println("PAss I3s");
    }
}

public class abstractclass {
public static void main(String[] args) {
    vehical bike=new Bike();
    bike.colour();
    bike.model();
    bike.starengine();

}
}
