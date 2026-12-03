package utility;

import java.util.regex.Pattern;

public class InputValidator {
	
	    public static boolean isEmpty(String str) {
	        return str == null || str.trim().isEmpty();
	    }
	    
	    public static boolean isValidEmail(String email) {
	        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
	        return Pattern.compile(emailRegex).matcher(email).matches();
	    }
	}


