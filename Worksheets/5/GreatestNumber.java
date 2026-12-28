import java.util.Scanner;
public class GreatestNumber{
    public static void main(String[]args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter first number:");
		int a=scanner.nextInt();
		System.out.println("Enter second number:");
		int b=scanner.nextInt();
		System.out.println("Enter third number:");
		int c=scanner.nextInt();
		
		//Compare the numbers using logical operators
		if (a>=b&&a>=c){
		    System.out.println(a+"is largest number");
		}else if(b>=a&&b>=c){
		    System.out.println(b+"is largest number");
		}else{
		    System.out.println(c+"is largest number");
	    }
		scanner.close();
	}
}	