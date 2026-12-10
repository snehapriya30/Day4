public class Task4{
    public static void main(String[] args) {
        int[] arr={2,3,4,5,6};
        int k=2;
        int sum=0;
        for(int i=k;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println("suffix sum:"+sum);
    }
    
}
