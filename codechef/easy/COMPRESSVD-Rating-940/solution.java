import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Write your code here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            int l=0;
            int r=1;
            while(r<n){
                if(arr[l]!=arr[r]){
                    l++;
                    arr[l]=arr[r];
                    r++;
                }
                else{
                    r++;
                }
            }
            System.out.println(l+1);
        }
    }
}