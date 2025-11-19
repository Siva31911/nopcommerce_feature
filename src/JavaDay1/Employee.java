package JavaDay1;

public class Employee {
 
 private int id;
 private String name;
 private double salary;

 
 public Employee() {
     id = 0;
     name = "Not Assigned";
     salary = 0.0;
 }

 
 public Employee(int empId, String empName, double empSalary) {
     id = empId;
     name = empName;
     salary = empSalary;
 }

 
 public int getId() {
     return id;
 }

 
 public void setId(int id) {
     this.id = id;
 }

 
 public String getName() {
     return name;
 }

 
 public void setName(String name) {
     this.name = name;
 }

 public double getSalary() {
     return salary;
 }

 public void setSalary(double salary) {
     this.salary = salary;
 }

 public void displayDetails() {
     System.out.println("Employee ID: " + id);
     System.out.println("Employee Name: " + name);
     System.out.println("Employee Salary: $" + salary);
 }

public class MainDefaultConstructor {
  public static void main(String[] args) {
      Employee emp1 = new Employee();

      emp1.setId(101);
      emp1.setName("Alice");
      emp1.setSalary(50000);

      System.out.println("Details of Employee using Default Constructor:");
      emp1.displayDetails();
  }
}

 

    public static void main(String[] args) {
        Employee emp2 = new Employee(102, "Bob", 60000);

        System.out.println("Details of Employee using Parameterized Constructor:");
        emp2.displayDetails();
    }

}



