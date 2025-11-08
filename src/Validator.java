public class Validator {
    public static boolean isValidEmail(String email) {
        if (email.isEmpty()) {
            System.out.println("Email is empty");
            return false;
            //the matches is from ai :)
        } else if (email.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            return true;
        } else {
            System.out.println("Invalid Email");
            return false;
        }
    }

    public static boolean isValidPhoneNumber(String phone_number) {
        if  (phone_number.isEmpty()) {
            System.out.println("Phone Number must not be empty");
            return false;
        } else if (phone_number.length() != 11) {
            System.out.println("Invalid Phone Number");
            return false;
        } else  {
            return true;
        }
    }
}
