public class countsubsetsEqualToK {

    // public static int helper(int arr[],int idx,int target){
    //     //base case
    //     if(target == 0)return 1;
    //     if(idx < 0)return 0;

    //     int notPick = helper(arr,idx-1,target);
    //     int pick = 0;
    //     if(arr[idx] <= target){
    //         pick = helper(arr,idx-1,target-arr[idx]);
    //     }
    //     return pick + notPick;

    // }

    public static int memoization(int arr[],int idx,int target,int dp[][]){
        if(target == 0)return 1;
        if(idx < 0)return 0;

        if(dp[idx][target] != -1)return dp[idx][target];

        int notPick = memoization(arr,idx-1,target,dp);
        int pick = 0;
        if(arr[idx] <= target){
            pick = memoization(arr,idx-1,target-arr[idx],dp);
        }

        return dp[idx][target] = pick + notPick;

    }

    public static void tabulation(int arr[],int target){
        int n = arr.length;
        int dp[][] = new int[n][target+1];
        for(int i=0;i<n;i++){
            dp[i][0] = 1;
        }

        if(arr[0] <= target){
            dp[0][arr[0]] = 1;

        }
        for(int i=1;i<n;i++){
            for(int j=0;j<=target;j++){
                int notPick = dp[i-1][j];
                int pick = 0;
                if(arr[i] <= j){
                    pick = dp[i-1][j-arr[i]];
                }
                dp[i][j] = pick + notPick;
            }
        }
        System.out.println(dp[n-1][target]);
    }
    public static void main(String args[]){
        int target = 7;
        int arr[] = {1,2,3,4,5,7};
        int n = arr.length;
       // System.out.println(helper(arr,n-1,target));
       //int dp[][] = new int[n][target+1];
    //    for(int i=0;i<n;i++){
    //     for(int j=0;j<=target;j++){
    //         dp[i][j] = -1;
    //     }
    //    }
    //    System.out.println(memoization(arr,n-1,target,dp));
       tabulation(arr,target);

    }
}
