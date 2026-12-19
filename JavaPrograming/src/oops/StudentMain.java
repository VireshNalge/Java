package oops;

public class StudentMain {

	public static void main(String[] args) {
		Student s1 = new Student(); 
		{
			s1.sid = 101;
			s1.sname= "Vee";
			s1.grade= 'A';
			s1.Data();
		}
		
		Student s2 = new Student(); 
		{
			s2.sid = 102;
			s2.sname= "Viresh";
			s2.grade= 'B';
			s2.Data();
		}

	}

}
