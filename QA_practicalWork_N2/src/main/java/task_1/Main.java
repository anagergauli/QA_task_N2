//Main კლასში შექმენით ორი განსხვავებული მომხმარებლის ობიექტი, მიანიჭეთ მათ
//მნიშვნელობები Setter მეთოდების გამოყენებით და გამოიძახეთ validateUser()
//მეთოდი ორივეზე.

package task_1;

public class Main {
    public static void main(String[] args) {
        // პირველი მომხმარებელი - ვალიდური მონაცემებით
        User user1 = new User();
        user1.setUsername("ana");
        user1.setPassword("SecretPass123");
        user1.setAge(20);
        user1.validateUser();

        // მეორე მომხმარებელი - არავალიდური მონაცემებით
        User user2 = new User();
        user2.setUsername("");
        user2.setPassword("short");
        user2.setAge(16);
        user2.validateUser();
    }
}
