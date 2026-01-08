import java.util.Scanner;
class UserInput
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int count = 0;
		String add[] = new String[10]; 
		int choice;
		do
		{
			System.out.println("choice 1: Adding students");
			System.out.println("choice 2: Listing students");
			System.out.println("choice 3: Exit");
			System.out.println("Enter your choice:");
			choice = sc.nextInt();		
			switch(choice)
			{
				case 1: 
				{
					if(count<10)
					{
						System.out.print("Enter name of the student : ");
						sc.nextLine();
						add[count] = sc.nextLine();
                        count++;						
					}
					else
						System.out.println("Student list is full");
				}
					break;
					
				case 2:
				{
					System.out.println("Your Student list is:");
					for(int i=0; i<count ; i++)
					{
						System.out.println(add[i]);
					}
				}
					break;
				case 3:
					break;
				default :
				{
						System.out.println("Invalid options");
					
				}
			}
        }while(choice<3);			
		
		
	}
}