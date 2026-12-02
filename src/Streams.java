import java.util.List;

public class Streams {

    public static void main(String[] args) {
        EmployeeDataBase employeeDataBase = new EmployeeDataBase();
        List<Employee> employeeList = employeeDataBase.getAllEmployees();
        for (Employee e:employeeList) {
            System.out.println(e.getEmployeeDepartment());
        }
    }
}
