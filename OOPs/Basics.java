//package OOPs;

public class Basics {
    public static void main(String args[]){
        Pen p1 = new Pen(); // ye h meri Pen class ka object aur maine constructor bhi bna diya
        // p1.color = "blue";
        // System.out.println(p1.color);
        //by calling fun
        p1.setColor("black");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);

        Student s1 = new Student();
        s1.calcPercentage(70, 90, 85);
        System.out.println(s1.percentage);

        s1.name = "yashu";
        System.out.println(s1.name);

        BankAccount myAcc = new BankAccount();
        myAcc.username = "yashasvi sharma";
        System.out.println(myAcc.username);

        //lekin hum pass ko access nhi kar skte kyuki uska access modifier private hai
        //myAcc.password = "abcd";
        myAcc.setPass("abcd");
        
    }
}

class BankAccount{
   public  String username;
   private String password;

   public void setPass(String pwd){
    password = pwd;
   }
    
}

 class Pen{
    String color;
    int tip;

    void setColor(String newColor){
        color = newColor;
    }

    void setTip(int newTip){
        tip = newTip;
    }
    
}

class Student{
    String name;
    int rollNo;
    int age;
    float percentage;

    void calcPercentage(int phy,int math,int chem){
        percentage = (math+phy+chem)/3;
    }

}
