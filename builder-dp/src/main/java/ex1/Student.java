package ex1;

public class Student {

    private int id;
    private String firstName;
    private String lastName;

    public static class Builder {
        private Student student = new Student();

        public Builder id(int id) {
            student.id = id;
            return this;
        }

        public Builder firstName(String firstName) {
            student.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            student.lastName = lastName;
            return this;
        }

        public Student build() {
            return student;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
}
