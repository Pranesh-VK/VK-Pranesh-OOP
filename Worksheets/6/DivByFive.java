public class DivByFive{
    public static void main(String[]args){
	    int count=0;
		for(int i=1;i<=100;i++){
		    //Check if the number is divisible by five
			if(i%5==0){
			    count++;
			}
		}
	System.out.println("count of numbers divisible by five is:"+count);
	}
}