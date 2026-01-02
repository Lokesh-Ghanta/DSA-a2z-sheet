public class alphabets {
    static void pattern1(int n){
        for(int i=0;i<=n;i++){
            for(char ch='A';ch<='A'+i;ch++){
                System.out.print(ch);

            }
            System.out.println("");
        }
    }
   static void pattern2(int n){
        for(int i=0;i<n;i++){
            for(char ch='A';ch<'A'+(n-i-1);ch++){
                System.out.print(ch);

            }
            System.out.println("");
        }
    } 
    public static void main(String[] args) {
        pattern2(5);
    }
    
}
