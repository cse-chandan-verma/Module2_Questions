class Student{
	int id;
	String name;
	long contactNumber;
	static String college;

	public void displayStudentDetails(){
		System.out.println("Student Id: "+id);
		System.out.println("Student name: "+name);
		System.out.println("Student's Contact Number: "+contactNumber);
		System.out.println("College name: "+college);
		System.out.println();
	}
}