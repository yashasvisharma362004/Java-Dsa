public class funOverloading {

    public static void main(String srgs[]){
        //fun name same hoga lekin parameters alag hai
        Calculator c1 = new Calculator();
        System.out.println(c1.sum(4,5));
        System.out.println(c1.sum((float)2.5,(float)(3.5)));
        System.out.println(c1.sum(10,20,30));
    }
}

class Calculator{
    int sum(int a,int b){
        return a+b;
    }

    float sum(float a,float b){
        return a+b;
    }

    int sum(int a,int b,int c){
        return a+b+c;
    }
}
