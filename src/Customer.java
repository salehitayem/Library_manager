public class Customer {
    private String name;
    private String phone_number;
    private String email;
    public Customer(String name, String phone_number) {
        this.name = name;
        phoneNumberValidation(phone_number);
    }
    public Customer(String name, String phone_number, String email) {
        this.name = name;
        phoneNumberValidation(phone_number);
        mailValidation(email);
    }

    private void mailValidation(String email) {
        if (Validator.isValidEmail(email)) {
            this.email = email;
        }
    }
    private void phoneNumberValidation(String phone_number) {
        if (Validator.isValidPhoneNumber(phone_number)) {
            this.phone_number = phone_number;
        }
    }
    //getters
    public String getName() {
        return name;
    }
    public String getPhone_number() {
        return phone_number;
    }
    public String getEmail() {
        return email;
    }
    //setters
    public void setName(String name) {
        this.name = name;
    }
    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
