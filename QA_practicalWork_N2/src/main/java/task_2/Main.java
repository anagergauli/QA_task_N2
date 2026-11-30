//main() მეთოდში შექმენით Admin კლასის ობიექტი, გამოიძახეთ displayUserInfo() და
//deleteUser() მეთოდები.

package task_2;

public class Main {
    public static void main(String[] args) {
        Admin admin = new Admin();
        admin.username = "admin_ana";
        admin.email = "ana.admin@example.com";

        // მეთოდების გამოძახება
        admin.displayUserInfo();
        admin.deleteUser("john_doe");
        admin.deleteUser("");
    }
}

