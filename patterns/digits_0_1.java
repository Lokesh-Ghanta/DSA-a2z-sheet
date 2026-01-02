public class digits_0_1 {
    static void pattern(int n){
        int st=1;
        for(int i=0;i<n;i++){
            if(i%2==0) st=1;
            else st=0;
            for(int j=0;j<=i;j++){
                System.out.print(st);
                st=1-st;
            }
            System.out.println(" ");

        }
    }   
       static void pattern1(int n){
        int num=0;
        for(int i=0;i<n;i++){
            for(int j=1;j<=i;j++){
                num=num+1;
                
                System.out.print(num);
            }
            System.out.println(" ");
        }
    }
   
    public static void main(String[] args){
        // pattern(5);
        // pattern1(5);
        pattern2(5);

    } 
static void pattern2(int n){
    int s=2*(n-1);
    for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            System.out.print(j);
        }
        for(int j=1;j<=s;j++){
            System.out.print(" ");
        }
        for(int j=i;j>=1;j--){
            System.out.print(j );
        }
        System.out.println(" ");
        s-=2;
    }
}
 

 
}
