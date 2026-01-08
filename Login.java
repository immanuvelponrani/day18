import java.util.Scanner;
class Login
{
	public static void main(String[] args)
	{
		String username[] = new String[10];
		String password[] = new String[10];
		Scanner sc = new Scanner(System.in);
		int option;
		int count=0;
	    do
	    {
	    	System.out.println("Option 1 : Login");
	    	System.out.println("Option 2 : Register");
	    	System.out.println("Option 3 : Exit");
	    	System.out.print("What you wanna Do: ");
	    	option = sc.nextInt();
	    	switch(option)
	    	{
	    		case 1:{
	    			System.out.print("Enter User Name: ");
					sc.nextLine();
					String user = sc.nextLine();
					System.out.print("Enter Password: ");
					String pwd = sc.nextLine();
					boolean found = false;
					for(int i=0;i<count;i++)
					{
							if (username[i].equals(user)&&password[i].equals(pwd))
						{
							found = true;
							break;
						}
					}
					if(found)
						System.out.println("Login successfully");
					else
						System.out.println("check username or password");
					break;
	    		}
	    		case 2:{
					if(count<username.length)
					{
						sc.nextLine();
							System.out.print("Enter User Name: ");
							username[count] = sc.nextLine();
							
							System.out.print("Enter Password: ");
							password[count] = sc.nextLine();
							count++;
					}
					else
						System.out.println("User limit reached");
					break;	
	    		}
	    		case 3:
	    			System.out.print("Exiting...THANKYOU ");
	    		    break;
				default:
	    			System.out.print("Invalid Option");
				    
	    	}
	    	
	    }while(option!=3);
	sc.close();
	}
}