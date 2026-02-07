package pkg1;

import org.junit.*;

public class CalculationTest3 {
	
	@Test
	public void testAdditionArray() {
		int[] arr = {13, 19};
		Calculation cal = new Calculation();
		int[] testArr = new int[2];
		
		testArr[0] = cal.addition(7, 6);
		testArr[1] = cal.addition(12, 7);
		
		Assert.assertArrayEquals(arr, testArr);
	}

	@Test
	public void testSubtractionArray() {
		int[] arr = {-9, 0};
		Calculation cal = new Calculation();
		int[] testArr = new int[2];
		
		testArr[0] = cal.subtraction(-5, -4);
		testArr[1] = cal.subtraction(-2, +1);
		
		Assert.assertArrayEquals(arr, testArr);
	}
	
	@Ignore
	public void ignoreClass(){
		System.out.println("this method ignores");
	}
	
	
}
