public class Inheritance {
    public static void main(String args[]){
        Fish Shark = new Fish();
        Shark.eat();//eats fun apne aap inherit kar liya

    }
    
}
//this is my single level inheritance animal class inherited by fish class
class Animal{
    String color;
    void eat(){
        System.out.println("Eats");
    }
    void breathe(){
        System.out.println("breathes");
    }

}

//Derived class
class Fish extends Animal{
    int fins;
    void swims(){
        System.out.println("swims in water");
    }
}
