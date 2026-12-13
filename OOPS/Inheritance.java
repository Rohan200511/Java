package OOPS;

class Employee{
    private int empID;
    private String name;
    private double salary;

    Employee(int empID , String name , double salary){
        if(salary <= 0){
            throw new NullPointerException("Invalid Salary");
        }
        if(name == null || name.isBlank()){
            throw new NullPointerException("Invalid Name");
        }
        this.empID = empID;
        this.name = name;
        this.salary = salary;
    }

    void displayDetails(){
        System.out.println(this.name + " " + this.empID + " " + this.salary);
    }

    void calculateAnnualSalary(){
        System.out.println("Annual Salary is: " + salary * 12);
    }

    protected double getSalary(){
        return salary;
    }

}

class Developer extends  Employee{
    private String lang;
    private double bonus;

    Developer(int empID , String name , double salary , String lang , double bonus){
        super(empID, name, salary);
        if(bonus <= 0){
            throw new NullPointerException("Invalid bonus");
        }
        this.lang = lang;
        this.bonus = bonus;
    }

    @Override 
    void displayDetails(){
        super.displayDetails();
        System.out.println(this.lang + " " + this.bonus);
    }
    @Override 
    void calculateAnnualSalary(){
        System.out.println(super.getSalary() * 12 + bonus);
    }
}

class Manager extends Employee{
    private int teamSize;
    private double bonus;

    Manager(int empID , String name , double salary ,int teamSize , double bonus){
        super(empID, name, salary);
        if(bonus <= 0){
            throw new NullPointerException("Invalid bonus");
        }
        this.teamSize = teamSize;
        this.bonus = bonus;
    }

    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println(this.teamSize + " " + this.bonus);
    }

    void calculateAnnualSalary(){
        System.out.println(super.getSalary() * 12 + bonus);
    }

} 

public class Inheritance {
    public static void main(String[] args) {
        Employee e = new Employee(101, "Aman", 30000);
        Developer d = new Developer(102,"Rohan", 50000, "Java", 60000);
        Manager m = new Manager(103, "Arjun", 70000, 10, 100000);
        
        System.out.println("------Employee details----------");
        e.displayDetails();
        System.out.println();
        System.out.println("------Developer Details------");
        d.displayDetails();
        System.out.println();
        System.out.println("--------------Manager Details--------");
        m.displayDetails();

        e.calculateAnnualSalary();
        System.out.println();
        d.calculateAnnualSalary();
        System.out.println();
        m.calculateAnnualSalary();
    }   
}
