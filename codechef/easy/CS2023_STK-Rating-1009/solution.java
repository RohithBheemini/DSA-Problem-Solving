import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = scanner.nextInt();
            }
            int max1=0;
            int max2=0;
            int cnt=0;
            for(int i=0;i<a.length;i++){
                if(a[i]!=0){
                    cnt++;
                }
                else{
                    if(cnt>=max1){
                        max1=cnt;
                    }
                    cnt=0;
                }
            }
            if(cnt>=max1) max1=cnt;
            cnt=0;
            for(int i=0;i<b.length;i++){
                if(b[i]!=0){
                    cnt++;
                }
                else{
                    if(cnt>=max2){
                        max2=cnt;
                    }
                    cnt=0;
                }
            }
            if(cnt>=max2) max2=cnt;
            if(max1>max2){
                System.out.println("Om");
            }
            else if(max1<max2){
                System.out.println("Addy");
            }
            else{
                System.out.println("Draw");
            }
        }
        // Your code goes here
    }
}
