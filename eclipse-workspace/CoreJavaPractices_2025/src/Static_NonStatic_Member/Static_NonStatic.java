package Static_NonStatic_Member;


class Student {

    // Static member (shared)
    static String schoolName = "ABC School";

    // Non-static member (unique for each object)
    String studentName;
    int age;

    // Non-static method
    void display() {
        System.out.println("Name: " + studentName);
        System.out.println("Age: " + age);
        System.out.println("School: " + schoolName);
    }

    // Static method
    static void showSchool() {
        System.out.println("School Name: " + schoolName);
    }
}

public class Static_NonStatic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   Student.showSchool();  // Calling static method

	        Student s1 = new Student();
	        s1.studentName = "Rahul";
	        s1.age = 20;

	        Student s2 = new Student();
	        s2.studentName = "Priya";
	        s2.age = 19;

	        s1.display();
	        s2.display();
	}

}
