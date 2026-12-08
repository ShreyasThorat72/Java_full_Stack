class Employee {
  float basic_salary = 50000;
}

class PermanentEmp extends Employee {
  void calculateSalary() {
    float da = 1.5f * basic_salary;
    float total = basic_salary + da;
    System.out.println("Permanent Employee Total Salary: ₹" + total);
  }
}

class TemporaryEmp extends Employee {
  void calculateSalary() {
    float da = 0.8f * basic_salary;
    float total = basic_salary + da;
    System.out.println("Temporary Employee Total Salary: ₹" + total);
  }
}

public class hierarchical {
  public static void main(String[] args) {
    PermanentEmp pe = new PermanentEmp();
    TemporaryEmp te = new TemporaryEmp();
                 pe.calculateSalary();
       te.calculateSalary();
  }
}
