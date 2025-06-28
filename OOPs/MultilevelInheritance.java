public class MultilevelInheritance {
    public static void main(String args[]){
        Dog d1 = new Dog();
        d1.eat();
        d1.legs = 4;
        System.out.println(d1.legs); 
    }
}

class Animal{
    String color;
    String breathe;
    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breaths");
    }

}

class Mammals extends Animal{
    int legs;

}

class Dog extends Mammals{
    String breed;
}
