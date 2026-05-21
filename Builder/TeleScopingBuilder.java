package Builder;

public class TeleScopingBuilder {
    private final String userId;
    private final String userName;
    private final String UserEmail;

    private TeleScopingBuilder(String userId, String userName, String userEmail) {
        this.userId = userId;
        this.userName = userName;
        this.UserEmail = userEmail;
    }

    // Step interface
    public interface UserIdStep {
        UserNameStep setUserId(String userId);
    }

    public interface UserNameStep {
        UserEmailStep setUserName(String userName);
    }

    public interface UserEmailStep {
        BuildStep setUserEmail(String userEmail); // Yeh line missing thi
    }

    public interface BuildStep {
        TeleScopingBuilder build();
    }

    // Builder implementation
    public static UserIdStep builder() {
        return new InternalBuilder();
    }

    // Internal builder implementation
    public static class InternalBuilder implements UserIdStep, UserNameStep, UserEmailStep, BuildStep {
        private String userId;
        private String userName;
        private String UserEmail;

        @Override
        public UserNameStep setUserId(String userId) {
            this.userId = userId;
            return this;
        }

        @Override
        public UserEmailStep setUserName(String userName) {
            this.userName = userName;
            return this;
        }

        @Override
        public BuildStep setUserEmail(String UserEmail) {
            this.UserEmail = UserEmail;
            return this;
        }

        @Override
        public TeleScopingBuilder build(){
            return new TeleScopingBuilder(userId, userName, UserEmail);
        }
    }

    @Override
    public String toString() {
        return "InternalBuilder [userId=" + userId + ", userName=" + userName + ", UserEmail=" + UserEmail + "]";
    }

}
