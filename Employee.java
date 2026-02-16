class Employee{
	int id, age, Salary, Incentive, YearOfExperince;
	String name, Role, mailId, PanNumber, DateOfBirth, gender, MaritalStatus, Branch,Department, ReportingManager, Designation;
	long contactNumber, AadharNumber, UANumber;
	static String Company;
	static String City;
	static String State;
	static String Country;

	public void DisplayEmployeDetails(){
		System.out.println("Employe details\n-------------------");
		System.out.println("Employee Id: "+id);
		System.out.println("Employee name: "+name);
		System.out.println("Email Id: "+mailId);
		System.out.println("Contact Number: "+contactNumber);
		System.out.println("Aadhar Number: "+AadharNumber);
		System.out.println("Pan Card Number: "+PanNumber);
		System.out.println("Date of Birth: "+DateOfBirth);
		System.out.println("Age: "+age);
		System.out.println("Gender: "+gender);
		System.out.println("Marital Status: "+MaritalStatus);
		System.out.println("Company: "+Company);
		System.out.println("Branch: "+Branch);
		System.out.println("Department: "+Department);
		System.out.println("Reporting Manager: "+ReportingManager);
		System.out.println("Designation: "+Designation);
		System.out.println("Salary: "+Salary);
		System.out.println("Role: "+Role);
		System.out.println("Incentive: "+Incentive);
		System.out.println("UA Number: "+UANumber);
		System.out.println("Year of experince: "+YearOfExperince);
		System.out.println("City: "+City);
		System.out.println("State: "+State);
		System.out.println("Country: "+Country);
		System.out.println();
	}

	public void Entry(){
		System.out.println("Welcome You!");
	}

	public void LogIn(){
		System.out.println("Loged In Successfully");
	}

	public void Task(){
		System.out.println("Task have been assigned you!!! Best of Luck");
	}

	public void Update(){
		System.out.println("Information Updated");
	}

	public void ShortBreak(){
		System.out.println("Have some tea and fresh up....");
	}

	public void Meeting(){
		System.out.println("Meeting sheduled with HR");
	}

	public void ReverseKT(){
		System.out.println("Reverse Knowlege Transfer!!!");
	}

	public void LongBreak(){
		System.out.println("Enjoy your Long break!!!");
	}

	public void LogOut(){
		System.out.println("Logged Out Successfully");
	}

	public void Exit(){
		System.out.println("Employee Exit Successfully");
	}
}