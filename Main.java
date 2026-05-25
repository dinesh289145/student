import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student student = new Student(101, "Dinesh", 90);

        StudentView view = new StudentView();

        StudentController controller =
                new StudentController(student, view);

        int choice;

        do {

            view.showMenu();
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    controller.showStudent();
                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String name = sc.nextLine();

                    controller.updateName(name);

                    System.out.println("Name Updated!");
                    break;

                case 3:

                    System.out.print("Enter New Marks: ");
                    int marks = sc.nextInt();

                    controller.updateMarks(marks);

                    System.out.println("Marks Updated!");
                    break;

                case 4:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);

        sc.close();
    }
}