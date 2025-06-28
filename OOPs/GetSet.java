public class GetSet {
    public static void main(String args[]){
        Pen p1 = new Pen();
       // p1.color = "blue";//direct access nhi kar skta get aur set ka use karna padega
        p1.setColor("blue");
        System.out.println(p1.getColor());
        p1.setTip(5);
        System.out.println(p1.getTip());

        p1.setColor("black");
        System.out.println(p1.getColor());

    }
}

class Pen{
   private String color;
   private int tip;

   String getColor(){
    return this.color;
   }

   void setColor(String newColor){
        this.color = newColor;
   }

   int getTip(){
    return this.tip;
   }

   void setTip(int tip){
    this.tip = tip;
   }
}
