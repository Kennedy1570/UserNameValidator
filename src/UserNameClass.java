/**
 * 
 */

/**
 * 
 */
import java.util.*;
public class UserNameClass {
	String name;
	public boolean isValid(String username) {
		if (username.length() <= 6) {
			return false;
		}
		if (!username.matches("[a-zA-Z0-9]+")) {
			return false;
		}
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
