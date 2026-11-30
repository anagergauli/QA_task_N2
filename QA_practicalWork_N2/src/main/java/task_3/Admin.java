//შექმენით კლასი Admin:
//● რომელიც იქნება User კლასისის მემკვიდრე
//● ასევე იმპლემენტაციას გაუკეთებს Access ინტერფეისს
//● displayRole() მეთოდმა უნდა დაბეჭდოს: "Role: Admin".
//● checkAccess() მეთოდმა უნდა დაბეჭდოს: "Access granted".

package task_3;

public class Admin extends User implements Access {
    @Override public void displayRole() {
        System.out.println("Role: Admin");
    }
    @Override public void checkAccess() {
        System.out.println("Access granted");
    }
}
