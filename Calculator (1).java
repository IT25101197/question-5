public class Calculator{
	public static void main(String[]arg){
	
		// Declare and initilaize variables.
		int result1 = square(add(multply(3, 4),multply(5, 7)));
		int result2 = add(square(add(4,7)), square(add(8, 3))); 
	
		// Print calcutions and results
		System.out.println("(3 ∗ 4 + 5 ∗ 7)^2 = " + result1);
		System.out.println("(4 + 7)^2 + (8 + 3)^2 = " + result2);

	}
	
	// Methods
	
	public static int add(int x, int y){
		return x + y;
	}
	

	public static int multply(int x, int y){
		return x * y;
	}
	
	
	public static int square(int x){
		return x * x;
	}
	
}
	