package model;

public class Student {
	
	    private int studentId;
	    private String firstName, lastName, email, phone;
	    private int deptId;

	    
	    public Student() {}

	    public Student(String firstName, String lastName, String email, String phone, int deptId) {
	        this.firstName = firstName;
	        this.lastName = lastName;
	        this.email = email;
	        this.phone = phone;
	        this.deptId = deptId;
	    }

	    public int getStudentId() { return studentId; }
	    public void setStudentId(int studentId) { this.studentId = studentId; }
	    public String getFirstName() { return firstName; }
	    public void setFirstName(String firstName) { this.firstName = firstName; }
	    public String getLastName() { return lastName; }
	    public void setLastName(String lastName) { this.lastName = lastName; }
	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }
	    public String getPhone() { return phone; }
	    public void setPhone(String phone) { this.phone = phone; }
	    public int getDeptId() { return deptId; }
	    public void setDeptId(int deptId) { this.deptId = deptId; }
	}


