package pack1;

public class PasswordValidator {
    
    public static boolean isValidPassword(String password) {
        // En az 8 karakter
        if (password.length() < 8) {
            return false;
        }
        
        // En az 1 büyük harf
        if (!password.matches(".*[A-Z].*")) {
            return false;
        }
        
        // En az 1 rakam
        if (!password.matches(".*\\d.*")) {
            return false;
        }
        
        return true;
    }
    
    public static String getPasswordErrorMessage(String password) {
        if (password.length() < 8) {
            return "Password must be at least 8 characters!";
        }
        
        if (!password.matches(".*[A-Z].*")) {
            return "Password must contain at least one uppercase letter!";
        }
        
        if (!password.matches(".*\\d.*")) {
            return "Password must contain at least one number!";
        }
        
        return "";
    }
}
