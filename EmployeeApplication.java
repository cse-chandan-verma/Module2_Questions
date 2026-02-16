import java.util.Scanner;

class EmployeeApplication{
	static Employe2 e1;
	
	public static void execution(){
		Scanner sc = new Scanner(System.in);
		boolean flag = true;

		do{
			System.out.println("Select Your Choice!!!\n---------------");
			System.out.println("1. Create Student");
			System.out.println("2. Read Student");
			System.out.println("3. Update Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Exit");

			int choice = sc.nextInt();

			switch(choice){
				case 1 : {
					e1 = new Employe2();
					System.out.print("Enter Id: ");
					int id = sc.nextInt();
					e1.setId(id);
					sc.nextLine();
					System.out.print("Enter Name: ");
					String name = sc.nextLine();
					e1.setName(name);
					System.out.print("Enter Contact Number: ");
					long contactNumber = sc.nextLong();
					e1.setContactNumber(contactNumber);
					sc.nextLine();
					System.out.print("Enter Company Name: ");
					String cn = sc.nextLine();
					e1.setCompanyName(cn);
					System.out.print("Enter Role in Company: ");
					String r = sc.nextLine();
					e1.setRole(r);
					break;
				}

				case 2 : {
					e1.employeDetails();
					break;
				}

				case 3 : {
					sc.nextLine();
					System.out.print("Enter New Name: ");
					String name = sc.nextLine();
					e1.setName(name);
					System.out.print("Enter New Contact Number: ");
					long contactNumber = sc.nextLong();
					e1.setContactNumber(contactNumber);
					sc.nextLine();
					System.out.print("Enter New Company Name: ");
					String cn = sc.nextLine();
					e1.setCompanyName(cn);
					System.out.print("Enter Role in Company: ");
					String r = sc.nextLine();
					e1.setRole(r);
					break;
				}

				case 4 : {
					e1 = null;
					System.out.println("Employe Data deleted!!");
					break;
				}

				case 5 : {
					flag = false;
					System.out.println("Thanks You!!! Visit Again");
					break;
				}

				default :{
					System.out.println("Invalid input!! Please Try Again");	
				}
			}
		}while(flag);
	}
}