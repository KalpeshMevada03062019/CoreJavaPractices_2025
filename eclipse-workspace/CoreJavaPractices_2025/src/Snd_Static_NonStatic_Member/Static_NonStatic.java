package Snd_Static_NonStatic_Member;

/*A static member belongs to the class itself, NOT to an individual object.

Meaning:

- Shared by all objects
- Memory allocated only once
- Can be accessed without creating an object
- Called using ClassName.member

✔ Static members include:
- Static variables
- Static methods
- Static blocks
- Static classes (inner classes)*/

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
/*Non-Static Members (Instance Members)
✔ Definition

A non-static member belongs to the object (instance).
Each object has its own copy.
Meaning:
- NOT shared
- Memory allocated every time an object is created
- To access them → create object first

✔ Non-static members include:
- Instance variables
- Instance methods
- Constructors*/