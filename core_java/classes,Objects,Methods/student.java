class Student {
    int rollno;
    String name;
    float percentage;
    String grade;

    Student(int rno, String n, float per, String g) {
        rollno = rno;
        name = n;
        percentage = per;
        grade = g;

        System.out.println("Roll No: " + rollno);
        System.out.println("Name: " + name);
        System.out.println("Percentage: " + percentage + " %");
        System.out.println("Grade: " + grade);
    }
}

class Faculty {
    int idno;
    String name;
    String subject;
    String contactno;

    Faculty(int no, String nm, String sub, String cno) {
        idno = no;
        name = nm;
        subject = sub;
        contactno = cno;

        System.out.println("ID No: " + idno);
        System.out.println("Name: " + name);
        System.out.println("Subject: " + subject);
        System.out.println("Contact No: " + contactno);
    }
}

public class student {
    public static void main(String args[]) {

        Student s = new Student(101, "Rahul", 85.5f, "A");

        Faculty f = new Faculty(
                201,
                "Sharma Sir",
                "Java Programming",
                "9876543210");
    }
}