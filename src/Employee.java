import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private int employeeId;
    private String employeeName;
    private int employeeSalary;
    private Department employeeDepartment;
    private List<Project> project;
}
