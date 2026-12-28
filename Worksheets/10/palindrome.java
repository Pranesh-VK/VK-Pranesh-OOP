import java.util.Scanner;
public class palindrome{
    public static void main(String[]args){
	    Scanner scanner=new Scanner(System.in);
		String rev="";
		System.out.println("Enter a string:");
		String str=scanner.nextLine();
		//Start from last character and move towards first
		for (int i=str.length()-1;i>=0;i--){
		    char ch=str.charAt(i);
			rev=rev+ch;
		}
    //Compare original and reverse strings
        if (str.equals(rev)){
		    System.out.println(str+" is a palindrome");
		}
		else{
		    System.out.println(str=" is not a palindrome");
		}
		scanner.close();
	}
}		    