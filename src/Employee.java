import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employee {
    private int employeeId;
    private String employeeName;
    private int employeeSalary;
    private Department employeeDepartment;
    private List<Project> project;
}
