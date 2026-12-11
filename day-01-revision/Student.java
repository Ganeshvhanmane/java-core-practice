public class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    String getGrade() {
        if(marks >= 75){
            return "Distinction";
        } else if(marks >= 40){
            return "Pass";
        } else {
            return "Fail";
        }
    }

    void printInfo() {
        System.out.println(name + " scored " + marks + ", result is " + getGrade());
    }

    public static void main(String[] args) {
        Student s1 = new Student("Ganesh", 76);
        Student s2 = new Student("Avi", 48);
        Student s3 = new Student("Balaji", 37);
        Student s4 = new Student("g1", 75);
        Student s5 = new Student("g2", 74);
        Student s6 = new Student("g3", 40);
        Student s7 = new Student("g4", 39);

        s1.printInfo();
        s2.printInfo();
        s3.printInfo();
        s4.printInfo();
        s5.printInfo();
        s6.printInfo();
        s7.printInfo();
    }
}