//შექმენით კლასი User, რომელსაც ექნება შემდეგი ველები:
//● username → String | password → String | age →  int
//მოთხოვნები:
//1. სამივე ველი უნდა იყოს private.
//2. თითოეული ველისთვის შექმენით Setter მეთოდი
//3. შექმენით მეთოდი validateUser(), რომელიც შეამოწმებს:
//○ თუ username ცარიელი არ არის
//○ თუ password შედგება მინიმუმ 8 სიმბოლოსგან
//○ თუ age არის 18 ან მეტი
//4. თუ სამივე პირობა სრულდება, დაბეჭდეთ "User validation passed", წინააღმდეგ
//შემთხვევაში დაბეჭდეთ "User validation failed".

package task_1;

public class User {
    private String username;
    private String password;
    private int age;

    // Setter მეთოდები
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password)
    {
        this.password = password;
    }
    public void setAge(int age) {
        this.age = age;
    }

    // მომხმარებლის ვალიდაცია
    public void validateUser() {
        if (username != null && !username.isEmpty() && password != null && password.length() >= 8 && age >= 18) {
            System.out.println("User validation passed");
        } else {
            System.out.println("User validation failed");
        }
    }
}

