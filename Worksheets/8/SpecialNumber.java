import java.util.Scanner;
public class SpecialNumber{
    public static void main(String[]args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=scanner.nextInt();
		int temp=Math.abs(n);
		int sum=0;
		while(temp>0){
		    int digit=temp%10;
			sum=sum+digit;
			temp=temp/10;
		}
	    if (sum%2==0){
	    System.out.println(n+"is a special number");
	    }
	    else{
	    System.out.println(n+"is not a special number");
	    }
	    scanner.close();
	}
}