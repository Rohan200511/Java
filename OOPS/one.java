package OOPS;

class Student{
    String name;
    final int rollNo;
    double marks;
    
    static int Count = 0;
    
    Student(){
        this.name = "God";
        this.rollNo = 1;
        this.marks = 100;
        Count++;
    }
    
    Student(String name , int rollNo){
        this.name = name;
        this.rollNo = rollNo;
        this.marks = 90.4;
        Count++;
    }

    Student(String name, int rollNo, double marks){
        this.name = name;
        this.marks = marks;
        this.rollNo = rollNo;
        Count++;
    }
    static void displayCount(){
        System.out.println("Total Students are: " + Count);
    }


    public void displayDetails(){
        System.out.println(this.name + " " + this.rollNo + " " + this.marks);
    }

    public boolean isPassed(){
        return this.marks >= 40;
    }
}


public class one {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Rohan", 154);
        Student s3 = new Student("Neha", 166, 80.2);
        
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();

        Student.displayCount();
    }
}

