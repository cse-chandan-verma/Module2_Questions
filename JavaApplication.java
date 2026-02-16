class JavaApplication{
	public static void execution(){
		Employee.Company = "Capegemini";
		Employee.City = "Bangalore";
		Employee.State = "Bangalore";
		Employee.Country = "India";

		Employee e1 = new Employee();
		e1.id = 1;
		e1.name = "Chandan";
		e1.mailId = "chandan000vrma@gmail.com";
		e1.contactNumber = 6284923743l;
		e1.AadharNumber = 123415439999l;
		e1.PanNumber = "ABC65826V";
		e1.DateOfBirth = "2-SEPT-2003";
		e1.age = 22;
		e1.gender = "Male";
		e1.MaritalStatus = "Single";
		e1.Branch = "Bengaluru";
		e1.Department = "Computer Science and Engineering";
		e1.ReportingManager = "Project Manager";
		e1.Designation = "Software Engineering Intern";
		e1.Salary = 45000;
		e1.Role = "Intern/ Trainee";
		e1.Incentive = 0;
		e1.UANumber = 2342323l;
		e1.YearOfExperince = 1;

		e1.DisplayEmployeDetails();
		e1.Entry();
		e1.LogIn();
		e1.Task();
		e1.Update();
		e1.ShortBreak();
		e1.Meeting();
		e1.ReverseKT();
		e1.LongBreak();
		e1.LogOut();
		e1.Exit();

	}
}