package streamAPI;

public class Student2 {
	int rollno;
	String name;
	double percent;

	public Student2(int rollno, String name, double percent) {
		this.rollno = rollno;
		this.name = name;
		this.percent = percent;
	}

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

	@Override
	public String toString() {
		return "Student [Roll No: " + rollno + ", Name:" + name + ", percent=" + percent + "]";
	}

	
}