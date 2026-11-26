public class User {
    private String userName;
    private String password;
    private final Flight[] flightArray = new Flight[20];

    public User() {
    }

    public Flight[] getFlightArray() {
        return flightArray;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
