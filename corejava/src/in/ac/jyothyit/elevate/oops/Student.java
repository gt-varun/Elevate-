
package in.ac.jyothyit.elevate.oops;
public class Student {
    private String usn;
    private String name;
    private int age;
    private String gender;

    public Student(String usn, String name, int age, String gender) {
        this.usn = usn;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Student{" + "usn=" + usn + ", name=" + name + ", age=" + age + ", gender=" + gender + '}';
    }
    
}


