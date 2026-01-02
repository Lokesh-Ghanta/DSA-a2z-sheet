import java.util.*;
public class pattern{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        pattern p=new pattern();
        // p.pattern1(n);
        p.pattern4(n);
         sc.close();
         }
    public void pattern1(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("*");
            }
            System.out.println("");
    }
    
    }
    public void  pattern2(int n){
        for(int i=0;i<n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
    }
    public void pattern3(int n){
        for(int i=0;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.err.print(j);
            }
            System.out.println("");
        }
    }
    public void pattern4(int n){
        for(int i=0;i<n;i++){
            for(int j=5;j>i;j--){
                System.out.print( "* ");
            }
            System.out.println("");
        }
    }
}
