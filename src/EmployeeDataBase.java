import java.util.List;
import java.util.Arrays;

public class EmployeeDataBase {
    public List<Employee> getAllEmployees() {
        Project p1 = new Project("p1", "Project1", "Client1");
        Project p2 = new Project("p1", "Project2", "Client2");
        Project p3 = new Project("p1", "Project3", "Client3");
        Project p4 = new Project("p1", "Project4", "Client4");
        Project p5 = new Project("p1", "Project5", "Client5");
        Project p6 = new Project("p1", "Project6", "Client6");
        Project p7 = new Project("p1", "Project7", "Client7");
        Project p8 = new Project("p1", "Project8", "Client8");
        Project p9 = new Project("p1", "Project9", "Client9");
        Project p10 = new Project("p1", "Project10", "Client10");

        Employee e1 = new Employee(1, "Employee1", 10000, Department.BACKEND, Arrays.asList(p1, p2));
        Employee e2 = new Employee(2, "Employee2", 20000, Department.FRONTEND, Arrays.asList(p3, p4));
        Employee e3 = new Employee(3, "Employee3", 30000, Department.ENGINEERING, Arrays.asList(p4, p5));
        Employee e4 = new Employee(4, "Employee4", 40000, Department.BACKEND, Arrays.asList(p5, p6));
        Employee e5 = new Employee(5, "Employee5", 50000, Department.ENGINEERING, Arrays.asList(p7, p8));
        Employee e6 = new Employee(6, "Employee6", 60000, Department.BACKEND, Arrays.asList(p9, p10));
        Employee e7 = new Employee(7, "Employee7", 70000, Department.IT, Arrays.asList(p1, p2));
        Employee e8 = new Employee(8, "Employee8", 80000, Department.FRONTEND, Arrays.asList(p3, p4));
        Employee e9 = new Employee(9, "Employee9", 90000, Department.BACKEND, Arrays.asList(p7, p8));
        Employee e10 = new Employee(10, "Employee10", 100000, Department.ENGINEERING, Arrays.asList(p4, p5));

        return Arrays.asList(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10);
    }
}
