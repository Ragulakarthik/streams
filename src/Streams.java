import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.stream.Stream;

public class Streams {

    public static void main(String[] args) {
        EmployeeDataBase employeeDataBase = new EmployeeDataBase();
        List<Employee> employees = employeeDataBase.getAllEmployees();

        //forLoop
//        for (Employee e:employees) {
//            System.out.println(e.getEmployeeDepartment());
//        }

        //forEach
//        employees.forEach(e -> System.out.println(e.getEmployeeName() + " : " + e.getEmployeeSalary()));

        //forEach- MethodReferencing
//        employees.forEach(System.out::println);

        //filter && collect employee id by even and odd
        List<Employee> employeeList = employees.stream()
                .filter(e -> e.getEmployeeId() % 2 != 0)
                .collect(Collectors.toList());
//        System.out.println(employeeList);

        //filter && collect employee salary greater than 50000
        List<Employee> employeeSalary = employees.stream()
                .filter(e -> e.getEmployeeSalary() > 50000)
                .collect(Collectors.toList());
//        System.out.println(employeeSalary);

        //filter && collect employee who is department of Backend
        List<Employee> employeeDepartment = employees.stream()
                .filter(e -> e.getEmployeeDepartment().equals(Department.IT) && e.getEmployeeSalary() > 30000)
                .collect(Collectors.toList());
//        System.out.println(employeeDepartment);

        //filter && collect employee who salary is >80000 and return only id, name and salary
        Map<Integer, String> employees1 = employees.stream()
                .filter(e -> e.getEmployeeSalary() > 50000)
                .collect(Collectors.toMap(Employee::getEmployeeId, Employee::getEmployeeName));
//        System.out.println(employees1);

        //map && distinct
        List<String> departments = employees.stream()
                .map(e -> e.getEmployeeDepartment().toString())
                .distinct()
                .collect(Collectors.toList());
//        System.out.println(departments);

        //map nested class attribute
        List<Stream<String>> projectNames = employees.stream()
                .map(e -> e.getProject()
                        .stream()
                        .map(p -> p.getProjectName())
                )
                .collect(Collectors.toList());
//        System.out.println(projectNames);


        //flat map
        List<String> clients = employees.stream()
                .flatMap(e -> e.getProject().stream())
                .map(p -> p.getClient())
                .distinct()
                .collect(Collectors.toList());
//        System.out.println(clients);



    }
}
