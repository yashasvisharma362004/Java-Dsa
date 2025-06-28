public class varArgs {

    public static void print(int ...numbers){
        for(int num : numbers){
            System.out.println(num);
        }
    }
    public static void basics(String str,int ...a){
        System.out.println(str);
        for(int i:a){
            System.out.println(a);
        }
    }
    public static void main(String args[]){
        //varArgs obj = new varArgs();
        int arr[] = {10,20,30,40,50};
        print(100,200,300,400,500);
        // obj.print(arr);

        // obj.print(1,2,3,4,5,6,7,8,9);

        // obj.basics("yashu", 100,200,300,400);


    }
}
