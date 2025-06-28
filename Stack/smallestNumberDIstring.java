public class smallestNumberDIstring {
    public static void main(String args[]){
        String str = "IIIDIDDD";
        StringBuilder res = new StringBuilder();
        int n = str.length();
        int low = 0;
        int high = 9;
        for(int i=0;i<n;i++){
             if(str.charAt(i) == 'I'){
                  low = low+1;
                  res.append(low);
             }
             else{
                high = high-1;
             }
        }
    }
}
