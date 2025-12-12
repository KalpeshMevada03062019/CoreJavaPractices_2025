package Fst_Class_Object;

class Student {
    // Properties (variables)
    String name;
    int age;

    // Method (action)
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Class_Object {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  // Creating an object of Student class
        Student s1 = new Student();

        // Assigning values
        s1.name = "Rahul";
        s1.age = 20;

        // Calling method
        s1.displayInfo();
	}

}
