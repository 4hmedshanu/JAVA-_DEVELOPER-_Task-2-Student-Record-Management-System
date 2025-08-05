package mainfile.studententity;

public class student {
	
	private String name;
	private int rollnumber;
	private String address;
	private int contact;
	private String Gender;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRollnumber() {
		return rollnumber;
	}
	public void setRollnumber(int rollnumber) {
		this.rollnumber = rollnumber;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getContact() {
		return contact;
	}
	public void setContact(int contact) {
		this.contact = contact;
	}
	public String getGender() {
		return Gender;
	}
	public void setGender(String gender) {
		Gender = gender;
	}
	public student(String name, int rollnumber, String address, int contact, String gender) {
		super();
		this.name = name;
		this.rollnumber = rollnumber;
		this.address = address;
		this.contact = contact;
		Gender = gender;
	}
	@Override
	public String toString() {
		return "student [name=" + name + ", rollnumber=" + rollnumber + ", address=" + address + ", contact=" + contact
				+ ", Gender=" + Gender + "]";
	}
	
	
	
	
//	public student() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
	
	
	
	
	
	
}
