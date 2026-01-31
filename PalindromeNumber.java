import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String args[]){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        System.out.print(isPalindrome(n));
    }
    public static boolean isPalindrome(int x) {
        int temp=x;
        int rev=0;
        while(x>0){
           int rem=x%10;
            rev=(rev*10)+rem;
            x/=10;
        }
        if(temp==rev){
            return true;
        }
        else{
            return false;
        }
    }
}
