import java.util.Scanner;
public class ReverseNumber{
    public static void main(String[]args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=scanner.nextInt();
		int tnum=n;
		int rev=0;
		while (tnum!=0){
		   int digit=tnum%10;
			rev=rev*10+digit;
			tnum=tnum/10;
		}
		System.out.println("Original number:"+n);
		System.out.println("Reverse number:"+rev);
	    scanner.close();
	}
}		    