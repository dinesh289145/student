class StudentController {

    private Student model;
    private StudentView view;

    public StudentController(Student model, StudentView view) {

        this.model = model;
        this.view = view;
    }

    public void showStudent() {

        view.displayStudent(model);
    }

    public void updateName(String name) {

        model.setName(name);
    }

    public void updateMarks(int marks) {

        model.setMarks(marks);
    }
}