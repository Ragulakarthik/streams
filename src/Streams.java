import java.util.*;
import java.util.stream.Collectors;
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

        //filter && collect employee salaryasc greater than 50000
        List<Employee> employeeSalary = employees.stream()
                .filter(e -> e.getEmployeeSalary() > 50000)
                .collect(Collectors.toList());
//        System.out.println(employeeSalary);

        //filter && collect employee who is department of Backend
        List<Employee> employeeDepartment = employees.stream()
                .filter(e -> e.getEmployeeDepartment().equals(Department.IT) && e.getEmployeeSalary() > 30000)
                .collect(Collectors.toList());
//        System.out.println(employeeDepartment);

        //filter && collect employee who salaryasc is >80000 and return only id, name and salaryasc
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

        //sorted
        List<Employee> salaryasc = employees.stream()
                .sorted(Comparator.comparing(e -> e.getEmployeeSalary()))
                .collect(Collectors.toList());
//        System.out.println(salaryasc);

        //descending sort
        List<Employee> salarydesc = employees.stream()
                .sorted(Collections.reverseOrder(Comparator.comparing(e -> e.getEmployeeSalary())))
                .collect(Collectors.toList());
//        System.out.println(salarydesc);

        //min and max
        Optional<Employee> maxSalaryEmployee = employees.stream()
                .max(Comparator.comparingInt(e -> e.getEmployeeSalary()));
//        System.out.println(maxSalaryEmployee);

        Optional<Employee> minSalaryEmployee = employees.stream()
                .min(Comparator.comparingInt(e -> e.getEmployeeSalary()));
//        System.out.println(minSalaryEmployee);

        //groupBy
        Map<Department, List<Employee>> groupByDept = employees.stream()
                .collect(Collectors.groupingBy(e -> e.getEmployeeDepartment()));
//        System.out.println(groupByDept);

        //groupBy with mapping
        Map<Department, List<String>> groupByDeptBymap = employees.stream()
                .collect(Collectors.groupingBy(
                                Employee::getEmployeeDepartment,
                                Collectors.mapping(
                                        Employee::getEmployeeName, Collectors.toList()
                                )
                        )
                );
//        System.out.println(groupByDeptBymap);

        //groupby with count with mapping
        Map<Department, Long> departmentGroupCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::getEmployeeDepartment, Collectors.counting()));
//        System.out.println(departmentGroupCount);

        //findFirst
        Employee firstEmployee = employees.stream()
                .filter(e -> e.getEmployeeSalary() > 10000)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Employee with that salary not found"));
//        System.out.println(firstEmployee);

        //find any
        Employee anyEmployee = employees.stream()
                .filter(e -> e.getEmployeeSalary() > 10000)
                .findAny()
                .orElseThrow(() -> new IllegalArgumentException("Employee with that salary not found"));
//        System.out.println(anyEmployee);

        //anyMatch, allMatch, noneMatch
        boolean dept = employees.stream()
                .filter(e -> e.getEmployeeDepartment().equals(Department.BACKEND))
                .allMatch(e -> e.getEmployeeDepartment().equals(Department.BACKEND));
//        System.out.println(dept);

        //limit
        List<Employee> list = employees.stream()
                .sorted(Comparator.comparing(Employee::getEmployeeSalary).reversed())
                .limit(1)
                .collect(Collectors.toList());
//        list.forEach(e -> System.out.println(e.getEmployeeName()));

        List<Employee> listofsorted = employees.stream()
                .sorted(Comparator.comparing(Employee::getEmployeeSalary).reversed())
                .limit(2)
                .skip(1)
                .collect(Collectors.toList());
        listofsorted.forEach(e -> System.out.println(e.getEmployeeName()));
    }
}
