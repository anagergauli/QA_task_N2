//შექმენით შვილი კლასი Admin, რომელიც მიიღებს მშობელი კლასის ველებს
//მემკვიდრეობით.
//Admin კლასში შექმენით მეთოდი deleteUser(String username), რომელიც მიიღებს
//მომხმარებლის სახელს:
//○ თუ სახელი ცარიელი არ არის, დაბეჭდოს "User deleted: " + username.
//○ სხვა შემთხვევაში დაბეჭდოს "Invalid username".

package task_2;

public class Admin extends User {
    public void deleteUser(String username) {
        if (username != null && !username.isEmpty()) {
            System.out.println("User deleted: " + username);
        } else {
            System.out.println("Invalid username");
        }
    }
}