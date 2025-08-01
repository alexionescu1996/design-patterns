package ex1;

public class UserDetails {

    private String username;
    private String password;

    public static class Builder {

        private UserDetails userDetails = new UserDetails();

        public Builder username(String username) {
            userDetails.username = username;
            return this;
        }

        public Builder password(String password) {
            userDetails.password = password;
            return this;
        }

        public UserDetails build() {
            return userDetails;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "CustomUserDetails{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
