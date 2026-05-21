// package Builder;

// public class Main {
//     public static void main(String[] args) {
//        User user1 = new User.UserBuilder()
//                 .setUserId("456452")
//                 .setUserName("Arijit")
//                 .setUserEmail("abc@gmail.com")
//                 .Build();

//         System.out.println("helo" + user1);
//     }
// }

package Builder;

public class Main {
    public static void main(String[] args) {
        TeleScopingBuilder tls1 = TeleScopingBuilder.builder().setUserId("1552").setUserName("Arijit")
                .setUserEmail("abc@email.com").build();
        System.out.println("Result: " + tls1);
    }
}
