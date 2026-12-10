public class Task3 {
    public static void main(String[] args) {
        int[] arr={2,3,4,5,6};
        int k=2;
        int sum=0;
        for(int i=0;i<=k;i++){
            sum+=arr[i];
        }
        System.out.println("prefix sum:"+sum);
    }
    
}
