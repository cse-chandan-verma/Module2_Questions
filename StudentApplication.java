import java.util.Scanner;

class StudentApplication{

	static Student s;
	public static void execution(){
		Student.college = "Lovely Professional University";

		Scanner sc = new Scanner(System.in);
		boolean flag = true;

		do{
			System.out.println("Select Your Choice!!!\n---------------");
			System.out.println("1. Create Student");
			System.out.println("2. Insert Student");
			System.out.println("3. Read Student");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");

			int choice = sc.nextInt();

			switch(choice){
				case 1: {
					s = new Student();
					System.out.println("New User has been created!");
					System.out.println();
					break;
				}

				case 2: {
					if(s == null){
						System.out.println("Create Student first!!");
						System.out.println();
						break;
					}
					System.out.print("Enter student id: ");
					s.id = sc.nextInt();
					System.out.print("Enter student name: ");
					s.name = sc.next();
					System.out.print("Enter Contact Number: ");
					s.contactNumber = sc.nextLong();
					System.out.println("Student Inserted");
					System.out.println();
					break;
				}

				case 3: {
					if(s != null){
						s.displayStudentDetails();
						System.out.println();
						break;
					}else{
						System.out.println("No Student found");
					}
					break;
				}

				case 4: {
					if(s == null){
						System.out.println("Create Student first!!");
						System.out.println();
						break;
					}
					System.out.print("Enter new Contact Number: ");
					s.contactNumber = sc.nextLong();
					System.out.println("Data Updated");
					System.out.println();
					break;
				}

				case 5: {
					s = null;
					System.out.println("Student has deleted.");
					System.out.println();
					break;
				}

				case 6: {
					System.out.println("Thanks You!!! Visit Again!");
					System.out.println();
					flag = false;
					break;
				}

				default : {
					System.out.println("Invalid Choice! Please Try Again");
					System.out.println();
				}
			}
		}while(flag == true);

	}	
}