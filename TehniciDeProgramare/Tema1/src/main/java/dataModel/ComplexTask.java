package dataModel;

import java.util.ArrayList;
import java.util.List;

public class ComplexTask extends Task {
    private String name;
    private List<Task> list;
    public ComplexTask(int idTask, String statusTask, String name)
    {
        super(idTask, statusTask);
        this.name=name;
        this.list=new ArrayList<>();
    }
        @Override
    public int estimateDuration() {
        if (list.isEmpty())
        {
            return 0;
        }
        else
        {
            int time=0;
            for (Task task : list) {
                time += task.estimateDuration();
            }
            return time;
        }
    }
    public void addTask(Task task)
    {
        list.add(task);
    }
    public void removeTask(Task task)
    {
        if (list.contains(task))
        {
            list.remove(task);
        }
        else
        {
            System.out.println("Acest task nu apartine listei de taskuri");
        }
    }

}
