import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
public class UserNameValidatorTest {
	/*UserNameClass nUser = new UserNameClass();*/
	private UserNameClass tester;
	///fresh tester for every test before they run
	@Before
	public void setup() {
		tester = new UserNameClass();
	}
	///test to check if length is valid
	@Test
	public void testIfLengthIsValid() {
		boolean result = tester.isValid("tobechukwu1");
		boolean result2 = tester.isValid("abc123");
		assertTrue(result);
		assertTrue(result2);
	}
	//test to check if alphanumeric
	@Test
	public void isAlphanumeric() {
		boolean result = tester.isValid("tobe476");
		assertTrue(result);
	}
	//test to check if there is atleast 1 digit
	@Test
	public void containsDigit() {
		boolean result = tester.isValid("22");
		assertTrue(result);
	}
	
	
}
