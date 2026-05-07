//practical4
import java.util.*;
public class Berkeley 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of nodes :");
		int n=sc.nextInt();
		int[] time=new int[n];
		int sum=0;
		for(int i=0;i<n;i++){
			System.out.print("enter time for node"+(i+1)+":");
			time[i]=sc.nextInt();
			sum+=time[i];
		}
		
		
		int avg=sum/n;
		System.out.println("\n Average time:"+avg);
		
		for(int i=0;i<n;i++){
			
			int adjust=avg-time[i];
			System.out.println("node"+(i+1)+"adjustment:"+adjust);
		}
		sc.close();
	}
}
