package Coding2026;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* Given a list of custom objects , sort the list based on various parameter of the object. Suppose you have list of employee object then sort the list based on name , salary etc. try to prepare this questions to solve using traditional way and using java 8 stream api.
 * 
 */
public class Employee {
	int id;
	String name;
	double salary;
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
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
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	public static void main(String args[]) {
        List<Employee> empList = new ArrayList<>();
        
		Employee emp = new Employee(1,"Sheetal",70000);
		Employee emp1 = new Employee(1,"Vanshika",15000);
		Employee emp2 = new Employee(1,"Hima",100000);
		
		empList.add(emp);
		empList.add(emp1);
		empList.add(emp2);
		
		empList.stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
		
		empList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).forEach(System.out::println);
		
		empList.sort(Comparator.comparing(Employee::getName).thenComparing(Employee::getSalary));


		
	}

}
