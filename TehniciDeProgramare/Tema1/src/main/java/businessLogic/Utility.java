package businessLogic;
import dataModel.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Utility {
    public static List<String> over40Hours(List<Employee> employees, TaskManagement taskManagement)
    {
        List<String> over40;
        over40=employees.stream().filter(e->taskManagement.calculateEmployeeWorkDuration(e.getIdEmployee())
        >40).sorted(Comparator.comparingInt(e->taskManagement.calculateEmployeeWorkDuration(e.getIdEmployee())))
                .map(Employee::getName).collect(Collectors.toList());
        return over40;
    }

}
