class StudentView {

    public void showMenu() {

        System.out.println("\n===== MENU =====");
        System.out.println("1. View Student");
        System.out.println("2. Update Name");
        System.out.println("3. Update Marks");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    public void displayStudent(Student s) {

        System.out.println("\n--- Student Details ---");
        System.out.println("ID    : " + s.getId());
        System.out.println("Name  : " + s.getName());
        System.out.println("Marks : " + s.getMarks());
    }
}