public class Task6 {
    public static void main(String[] args) {
        int[] arr={2,3,4,5,6,7};
        int n=arr.length;
        int k=3;
        int suffix[]=new int[n];
        suffix[n-1]=arr[n-1];
        for(int i=n-2;i>=0;i++){
            suffix[i]=suffix[i+1]+arr[i];
        }
        System.out.println(suffix[n-k]);
    }
    
}
