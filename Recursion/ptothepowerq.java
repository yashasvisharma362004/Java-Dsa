public class ptothepowerq {

    //the time and space com of the below code is O(logq)

    public static int pkiPowerq(int p,int q){
        if(q == 0){
            return 1;
        }
        int smallAns = pow(p,q/2);
        if(q%2 == 0){
            //even case
            return smallAns*smallAns;
        }
        else{
            return smallAns*smallAns*p;
        }
    }

    //the time and space com of the below fun is code is O(q)

    public static int pow(int p,int q){
        if(q == 0){
            return 1;//base case
        }
        //return pow(p,q-1)*p;
        int smallAns = pow(p,q-1);
        return smallAns*p; 
    }
    public static void main(String[] args) {
        int p = 2;
        int q = 5;
        System.out.println(pow(p, q));

        System.out.println();
        System.out.println(pkiPowerq(p, q));
    }
}
