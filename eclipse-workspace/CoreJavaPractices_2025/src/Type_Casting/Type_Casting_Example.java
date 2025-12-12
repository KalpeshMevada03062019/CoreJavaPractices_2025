package Type_Casting;

public class Type_Casting_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Implicit (widening) - Auto-Up Casting : small → big
        int a = 5;
        double b = a;

        // Explicit (narrowing) - Explicit Down Casting : big → small
        double x = 12.75;
        int y = (int) x;

        System.out.println("Widening result: " + b);
        System.out.println("Narrowing result: " + y);
	}

}
