//Program to check if a number is a Palindrome in Java using a method

public class Palindrome {

    public static int  isPalindrome(int num){

      int orig_Num=num;
      int rev=0;
      
      while (num>0) {
      int lD=num%10;
      rev=(rev*10)+lD;
      num=num/10;
      }

      System.out.println("Reversed no. is:"+rev);
    
      if (orig_Num==rev) {
        System.out.println(orig_Num+" is Palindrome");
        
      }else{
        System.out.println(orig_Num+" is not palindrome");
      }
      return rev;
      
    }

    public static void main(String[] args){
    
    isPalindrome(754);
    isPalindrome(181);
 
    }    
}
    
