//შექმენით მშობელი კლასი User, რომელსაც ექნება შემდეგი ველები:
//● username → String | email → String
//მოთხოვნები:
//1. ორივე ველი უნდა იყოს protected.
//2. შექმენით მეთოდი displayUserInfo(), რომელიც დაბეჭდავს მომხმარებლის სახელსა
//და Email -ს.

package task_2;

public class User {
    protected String username;
    protected String email;
    public void displayUserInfo() {
        System.out.println("Username: " + username + ", Email: " + email);
    }
}
