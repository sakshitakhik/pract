import java.util.*;
public class TokenRing
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of processes:");
		int n=sc.nextInt();
		System.out.print("Enter proceess holding ttookemm (0to"+(n-1)+"):");
		int token=sc.nextInt();
		int choice;
		do{
			System.out.println("Enter the process requesting critical section:");
			int req=sc.nextInt();
			System.out.println("token passing:");
			while(token!=req){
				System.out.println("Token passed from process "+token+"to process"+((token+1)%n));
				token=(token+1)%n;
			}
			System.out.println("\nprocess"+req+"enetr critical section");
			System.out.println("Process"+req+"exits critical section");

			token=(token+1)%n;
			System.out.print("do you want to continue?(1/0):");
			choice=sc.nextInt();
		}
		while(choice==1);
		sc.close();
			}
	}

