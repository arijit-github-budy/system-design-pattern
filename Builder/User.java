package Builder;

public class User {
    private final String userId;
    private final String userName;
    private final String userEmail;

    private User(UserBuilder builder) {
        this.userId = builder.userId;
        this.userName = builder.userEmail;
        this.userEmail = builder.userEmail;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    // inner class to create object

    static class UserBuilder {
        private String userId;
        private String userName;
        private String userEmail;

        public UserBuilder(){}
       
        public UserBuilder setUserId(String userId) {
            this.userId = userId;
            return this;
        }
       
        public UserBuilder setUserName(String userName) {
            this.userName = userName;
            return this;
        }
       
        public UserBuilder setUserEmail(String userEmail) {
            this.userEmail = userEmail;
            return this;
        }
       

        public User Build(){
            User user = new User(this);
            return user;
        }

        
    }
    @Override
    public String toString() {
        return "UserBuilder [userId=" + userId + ", userName=" + userName + ", userEmail=" + userEmail + "]";
    }
}
