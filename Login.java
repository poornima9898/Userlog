class UserLogin {

    private String userId;
    private String userPassword;

    // Constructor to set credentials
    UserLogin(String userId, String userPassword) {
        this.userId = userId;
        this.userPassword = userPassword;
    }

    // Method to authenticate user
    public void authenticate(String enteredUser, String enteredPass) {

        if (userId.equals(enteredUser) && userPassword.equals(enteredPass)) {
            System.out.println("Access Granted");
        } else {
            System.out.println("Access Denied");
        }
    }

    public static void main(String[] args) {

        UserLogin login = new UserLogin("poo123", "pass@123");

        // Simulated user input
        login.authenticate("poo123", "pass@123");
    }
}
