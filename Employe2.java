public class Employe2{
	private int id;
	private String name;
	private long contactNumber;
	private String email;
	private String password;
	private String companyName;
	private String role;
	private static String state = "Karnatka";
	private static String city = "Bangalore";
	private static String country = "India";


	public int getId(){
		return id;
	}

	public void setId(int id){
		this.id = id;
	}

	public String getName(){
		return name;
	}

	public void setName(String name){
		this.name = name;
	}

	public long getContactNumber(){
		return contactNumber;
	}

	public void setContactNumber(long contactNumber){
		this.contactNumber = contactNumber;
	}


	public String getCompanyName(){
		return companyName;
	}

	public void setCompanyName(String companyName){
		this.companyName = companyName;
	}

	public String getRole(){
		return role;
	}

	public void setRole(String role){
		this.role = role;
	}

	public void employeDetails(){
		System.out.println("Employee details\n------------------");
		System.out.println("Id: "+getId());
		System.out.println("Name: "+getName());
		System.out.println("Contact Number: "+getContactNumber());
		System.out.println("Company Number: "+getCompanyName());
		System.out.println("Role: "+getRole());
		System.out.println("City: "+city);
		System.out.println("State: "+state);
		System.out.println("Country: "+country);
		System.out.println();
	}
}