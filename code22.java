public class code22 {
    public static void main(String[] args) {
        int n=12345678;
        while(n>0){
        int lastdigit =n%10;
        System.out.print(lastdigit + " ");
        n=n/10;

        }
        System.out.println();
        
    }
    
}
