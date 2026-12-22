//Program 2: Employee Salary Calculation: Create an abstract class Employee with an abstract method calculateSalary(). Implement it in PermanentEmployee and ContractEmployee.



abstract class Employee {
    String name;

    Employee(String n) {
        name = n;
    }

    abstract void calculateSalary();
}

class PermanentEmployee extends Employee {
    PermanentEmployee(String n) {
        super(n);
    }

    void calculateSalary() {
        int basic = 30000;
        int hra = 10000;
        int bonus = 5000;

        System.out.println(name + "'s Salary = " +
            (basic + hra + bonus));
    }
}

class ContractEmployee extends Employee {
    ContractEmployee(String n) {
        super(n);
    }

    void calculateSalary() {
        int workingDays = 25;
        int dailyWage = 1000;

        System.out.println(name + "'s Salary = " +
            (workingDays * dailyWage));
    }
}

class EmployeeSalaryCalculation{
    public static void main(String args[]) {
        PermanentEmployee p =
            new PermanentEmployee("Rahul");

        ContractEmployee c =
            new ContractEmployee("Amit");

        p.calculateSalary();
        c.calculateSalary();
    }
}