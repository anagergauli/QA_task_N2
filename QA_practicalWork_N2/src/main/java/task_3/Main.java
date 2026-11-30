//Main კლასში:
//● შექმენით Admin კლასის ობიექტი, მიანიჭეთ username -ს მნიშვნელობა და
//გამოიძახეთ ორივე მეთოდი.

package task_3;

public class Main {
    public static void main(String[] args) {
        Admin admin = new Admin();
        admin.username = "super_admin";

        // მეთოდების გამოძახება
        admin.displayRole();
        admin.checkAccess();
    }
}
