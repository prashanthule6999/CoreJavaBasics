package AllConcepts;

public class Encapsulation_Concept {

	private String fname;

	private String lname;

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public static void main(String[] args) {
		Encapsulation_Concept obj = new Encapsulation_Concept();
		
		System.out.println(obj.getFname());
		System.out.println(obj.getLname());
	}

}
