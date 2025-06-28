public class Abstraction {
    public static void main(String args[]){
//basic idea de dete hai implement nhi karte
        Horse h = new Horse();
        h.eat();
        h.walk();
        Chicken c1 = new Chicken();
        c1.eat();
        c1.walk();

        System.out.println(h.color);//brown print hoga
        Mustang myHorse = new Mustang();
    }
}

abstract class Animal{
    //we can make constructor of an abstract class
    String color;
    Animal(){
        System.out.println("Animal constructor called");
        //color = "brown";
    }
    void eat(){
        System.out.println("Animal eats");
    }
//abstract class vo hoti h jiska koi object nhi hota
    abstract void walk();// abstract fun vo hota h jiska koi implementation nhi hota
}

class Horse extends Animal{
    Horse(){
        System.out.println("Horse constructor called");
    }
    void changeColor(){
        color = "dark brown";
    }
    void walk(){
        System.out.println("walks on 4 legs");
    }
}

class Mustang extends Horse{
    Mustang(){
        System.out.println("Mustang constructor called");
    }
}

class Chicken extends Animal{
    void changeColor(){
        color = "yellow";
    }
    void walk(){
        System.out.println("walks on 2 legs");
    }
}
