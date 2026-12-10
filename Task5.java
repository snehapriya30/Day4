public class Task5 {
    public static void main(String[] args) {
        int[] arr={2,3,4,5,6,7};
        int n=arr.length;
        int k=3;
        int prefix[]=new int[n];
        prefix[0]=arr[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        System.out.println(prefix[k-1]);
    }
    
}
