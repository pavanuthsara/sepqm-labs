package pkg1;

import org.junit.*;

public class CalculationTest2 {
	
	Calculation testCalc = new Calculation();
	
	//following method runs before each test case
	@Before
	public void beforeAnnotation(){
		System.out.println("Before");
	}

	@Test
	public void testAddition() {
		int a = 15;
		int b = 20;
		int expectedResult = 35;
		int result = testCalc.addition(a,b);
		Assert.assertEquals(expectedResult, result);
	}

	@Test
	public void testSubtraction() {
		int a = 20;
		int b = 3;
		int expectedResult = 17;
		int result = testCalc.subtraction(a, b);
		Assert.assertEquals(expectedResult, result);
	}

}
