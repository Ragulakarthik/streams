import java.util.*;
import java.util.stream.Collectors;

public class Practice {
    public static void main(String[] args) {
        //given list of integers , remove duplicates and sort them in descending order
        List<Integer> integers = Arrays.asList(5, 3, 1, 3, 2, 5, 4);
        List<Integer> reverse = integers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
//        System.out.println(reverse);

        //from a list of integers, find all odd numbers and return all their squares.
        List<Integer> integers1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> squares = integers1.stream()
                .filter(i -> i % 2 != 0)
                .map(i -> (int) Math.pow(i, 2))
                .collect(Collectors.toList());
//        System.out.println(squares);


        //we have list of integers, get 2nd and 3rd elements from it and return them in a list.
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        List<Integer> list1 = list.stream()
                .skip(1)
                .limit(2)
                .collect(Collectors.toList());
//        System.out.println(list1);

        List<Integer> list2 = Arrays.asList(20, 10, 10, 45, 30, 45, 5, 20);
        Optional<Integer> secondHighest = list2.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
//        System.out.println(secondHighest.isPresent() ? secondHighest.get() : "Not Found");

        //given list of integers divide them into even and odd
        List<Integer> list3 = Arrays.asList(1, 2, 3, 4, 5);
        Map<Boolean, List<Integer>> partionBy = list3.stream()
                .collect(Collectors.partitioningBy(i -> i % 2 == 0));
//        System.out.println(partionBy);

        //have a list of strings , find longest string in a list
        List<String> listOfStrings = Arrays.asList("Java", "Spring Boot", "API");
        String collect = listOfStrings.stream()
                .max(Comparator.comparingInt(s -> s.length()))
                .get();
//        System.out.println(collect);

        //from the list of employees sort employees by salary and then by name
        EmployeeDataBase employeeDataBase = new EmployeeDataBase();
        List<Employee> employees = employeeDataBase.getAllEmployees();
        List<Employee> collect1 = employees.stream()
                .sorted((e1, e2) -> {
                    if (e1.getEmployeeSalary() > e2.getEmployeeSalary()) {
                        return 1;
                    } else if (e1.getEmployeeSalary() < e2.getEmployeeSalary()) {
                        return -1;
                    } else {
                        return e1.getEmployeeName().compareTo(e2.getEmployeeName());
                    }
                })
                .collect(Collectors.toList());
//        collect1.forEach(e -> System.out.println(e.getEmployeeName() + " : " + e.getEmployeeSalary()));

    }
}
