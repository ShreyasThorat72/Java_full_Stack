class Student
{
    int rollno;
    String name;

    public Student(int rollno,String name) {
        this.rollno=rollno;
        this.name=name;
    }

    
}

class Array_objects
{
    public static void main(String[] args) {
        
        Student arr[]=new Student[2];

        arr[0]=new Student(1,"aman");
        arr[1]=new Student(2,"Shreyas");

       for(Student s:arr)
       {
        System.out.println(s.rollno+" "+ s.name);
       }
    }
}