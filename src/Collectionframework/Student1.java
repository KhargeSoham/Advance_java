package Collectionframework;

public class Student1 {
	int rollno;
	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPercent() {
		return percent;
	}

	public void setPercent(double percent) {
		this.percent = percent;
	}

	String name;
	double percent;

	public Student1(int rollno, String name, double percent) {
		this.name = name;
		this.percent = percent;
		this.rollno = rollno;

	}

	public String tostring() {
		return "Students Data /n Roll no: " + rollno + "Name: " + name + "Percent: " + percent + "/n/n";
	}
}