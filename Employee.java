import java.util.Scanner;
class Employee
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		String Employee[] = new String[10];
		int count =0;
		int choice ;
		
		do{
			System.out.println("choice 1: Add Employee");
			System.out.println("choice 2: List Employee");
			System.out.println("choice 3: Exit");
			System.out.println("Enter your choice : ");
			choice = sc.nextInt();
			switch(choice)
			{
				case 1:
				{
					if(count<10)
					{
						sc.nextLine();
						System.out.println("Enter Employee Name:");
						Employee[count] = sc.nextLine();
						count++;
					}
					else
						System.out.println("Employee List is full");
						
					break;
					
				}
				case 2:
				{
					System.out.print("Your Employees are: ");
					for(int i=0; i<count;i++)
					{
						System.out.println(Employee[i]);
					}
				}
					break;
				case 3:
				{
					break;
				}
				default :
				{
						System.out.println("Invalid options");
					
				}
			}
			
		}while(choice!=3);
		sc.close();
	}
}