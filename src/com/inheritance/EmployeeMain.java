package com.inheritance;

class Employee {
    String name;
    double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateAnnualSalary() {
        return baseSalary; 
    }
}

class Manager extends Employee {
    double bonus;
    int numberOfEmployeesManaged;

    public Manager(String name, double baseSalary, double bonus, int numberOfEmployeesManaged) {
        super(name, baseSalary);
        this.bonus = bonus;
        this.numberOfEmployeesManaged = numberOfEmployeesManaged;
    }

    public double calculateManagerSalary() {
        return baseSalary + bonus;
    }
}

class Engineer extends Employee {
    int projectCount;

    public Engineer(String name, double baseSalary, int projectCount) {
        super(name, baseSalary + projectCount * 1000); 
        this.projectCount = projectCount;
    }

    public double calculateEngineerSalary() {
        return baseSalary;
    }
}

class Salesperson extends Employee {
    double commissionRate;
    double totalSales;

    public Salesperson(String name, double baseSalary, double commissionRate, double totalSales) {
        super(name, baseSalary + commissionRate * totalSales); 
        this.commissionRate = commissionRate;
        this.totalSales = totalSales;
    }

    public double calculateSalespersonSalary() {
        return baseSalary;
    }
}


public class EmployeeMain {
	public static void main(String[] args) {

        Employee manager = new Manager("Alice", 50000, 10000, 5);
        System.out.println(manager.calculateAnnualSalary()); 
        System.out.println(((Manager) manager).calculateManagerSalary()); 

        Employee engineer = new Engineer("Bob", 70000, 5);
        System.out.println(engineer.calculateAnnualSalary()); 
        System.out.println(((Engineer) engineer).calculateEngineerSalary()); 

        Employee salesperson = new Salesperson("Charlie", 40000, 0.1, 200000);
        System.out.println(salesperson.calculateAnnualSalary()); 
        System.out.println(((Salesperson) salesperson).calculateSalespersonSalary()); 
    }
}
