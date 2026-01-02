public class reverse_triangle {
    static void pattern(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
        for(int i =0;i<n-1;i++){
            for(int j=n-1;j>i-1;j--){
                System.out.print("* ");
            }
            System.out.println(" ");

        }
    }
    public static void main(String[] args){
        int n=5;
        pattern(n);

    }
}
