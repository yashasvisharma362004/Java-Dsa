public class funOverriding {
    public static void main(String args[]){
        //parent and child classes both contain the same fun with a diff definition
        Deer d1 = new Deer();
        d1.eat(); // hum jis class ka object banayege vi usi class ke fun ko call karega
    }
}
class Animal{
    void eat(){
        System.out.println("eat anything");
    }
}

class Deer extends Animal{
    void eat(){
        System.out.println("eat grass");
    }
}

