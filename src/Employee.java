import java.util.*;
import java.util.stream.Collectors;

public class Employee {


    private String name;
    private String role;
    private int id;
    private int salary;

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Employee() {
    }

    public Employee(int id, String role, String name, int salary) {
        this.id = id;
        this.role = role;
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", role='" + role + '\'' +
                ", id=" + id +
                '}';
    }

//    List<Employee> employee = Arrays.asList(
//                new Employee(12, "Developer", "Dipesh", 789),
//                new Employee(24, "HR", "Dip", 3425),
//                new Employee(45, "Developer", "Deep", 23872));

    public void findDevs() {
        List<Employee> employee = Arrays.asList(
                new Employee(12, "Developer", "Dipesh", 78999),
                new Employee(24, "HR", "Dip", 3425),
                new Employee(45, "Developer", "Deep", 23872)
        );
        List<String> developer = employee.stream()
                .filter(e -> e.getRole().equals("Developer"))
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println(developer);
    }

    public void sortSalary() {
        List<Employee> employee = Arrays.asList(
                new Employee(12, "Developer", "Dipesh", 7890980),
                new Employee(24, "HR", "Dip", 3425),
                new Employee(45, "Developer", "Deep", 23872)
        );
    List<Employee> sorted = employee.stream()
            .sorted(Comparator.comparing(Employee::getSalary))
            .collect(Collectors.toList());

        System.out.println(sorted);
    }
}