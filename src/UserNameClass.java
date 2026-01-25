/**
 * 
 */

/**
 * 
 */
import java.util.*;
/*Username class to check if username is >6, alphanumeric and has a digit*/
public class UserNameClass {
	String name;
	public boolean isValid(String username) {
		if (username.length() < 6) {
			return false;
		}
		/*regex for alphanumeic check*/
		if (!username.matches("[a-zA-Z0-9]+")) {
			return false;
		}
		/*regex for if username contains atleast a digit check*/
		if (!username.matches(".*\\d.*")) {
			return false;
		}
		return true;
		
	}
	public static void main(String[] args) {
		UserNameClass username = new UserNameClass();
		Scanner input = new Scanner(System.in);
		System.out.print("Please enter username: ");
		String name = input.next();
		
		username.name = name;
		System.out.print(username.name);
		System.out.println();
		System.out.print(username.isValid(username.name));
		
		input.close();
		
		
	}
	
}
