package businessLogic;
import dataModel.Task;
import java.io.Serializable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManagement {
    private Map<Integer, List<Task>> map;
    public TaskManagement()
    {
        this.map=new HashMap<Integer, List<Task>>();
    }
    public void assignTaskToEmployee(int idEmployee, Task task)
    {
        map.putIfAbsent(idEmployee,new ArrayList<>());
        map.get(idEmployee).add(task);
    }
    public int calculateEmployeeWorkDuration(int idEmployee)
    {
        List<Task> tasks=map.get(idEmployee);
        int time=0;
        if(tasks==null)
        {
            return 0;
        }
        for(Task task:tasks)
        {
            if("Completed".equals(task.getStatusTask()))
            {
                time+=task.estimateDuration();
            }
        }
        return time;
    }

    public void modifyTaskStatus(int idEmployee, int idTask)
    {
        List<Task> tasks=map.get(idEmployee);
        if(tasks==null)
        {
            System.out.println("Angajatul nu are taskuri");
            return;
        }
        for(Task task:tasks)
        {
            if(task.getIdTask()==idTask)
            {
                if(task.getStatusTask().equals("Completed"))
                {
                    task.setStatusTask("Uncompleted");
                }
                else
                {
                    task.setStatusTask("Completed");
                }
            }
        }
    }

    public List<Task> getTasksForEmployee(int idEmployee) {
        return map.getOrDefault(idEmployee, new ArrayList<>());
    }
}
