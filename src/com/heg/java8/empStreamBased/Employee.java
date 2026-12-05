package com.heg.java8.empStreamBased;

public class Employee {
	private int id;
    private String name;
    private int age;
    private double salary;
    private String department;
    private String strSalary;
    

    public Employee(int id, String name, int age, double salary, String department, String strSalary) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.department = department;
		this.strSalary = strSalary;
	}

	public String getStrSalary() {
		return strSalary;
	}

	public void setStrSalary(String strSalary) {
		this.strSalary = strSalary;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}
