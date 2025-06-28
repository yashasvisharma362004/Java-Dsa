public class Hierarchial {
    public static void main(String args[]){
        // a parent class inherited by more than one derived class
        Dog d1 = new Dog("buddy");
        Cat c1 = new Cat("Whiskers");

        d1.bark();
        d1.speak();

        c1.speak();
        c1.meow();

    }
}
class Animal{
    String name;
    //constructor
   public Animal(String name){
        this.name = name;
    }
    //method 
    public void speak(){
        System.out.println("make a sound");
    }
}

// child class Dog inherits Animal
class Dog extends Animal{
    //constructor 
    public Dog(String name){
        super(name);
    }

    public void bark(){
        System.out.println(name + "barks");
    }
}

// child class cat extends Animal
class Cat extends Animal{
    //constructor
    public Cat(String name){
        super(name);
    }
    public void meow(){
        System.out.println(name + "meows");
    }
}
