package todo;

import javax.management.OperationsException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Todo {
    static List<String> list = new ArrayList<>();
    static List<String> completedTasks = new ArrayList<>();

    public void add_task(String task) {
        if(!specialCharacterCheck(task)) {
            if(!list.contains(task))
                list.add(task.trim());
            else
                throw new IllegalArgumentException("You can't add duplicate task");
        }
        else
            throw new IllegalArgumentException("Task name include not allowed characters");
    }

    private boolean specialCharacterCheck(String task)
    {
        Pattern validatePattern = Pattern.compile("([#\\$%\\^&\\*\\(\\)])");
        Matcher matcher = validatePattern.matcher(task);
        return matcher.find();
    }

    public List<String> getAll() {
        return list;
    }

    public void clearTaskList() {
        list.clear();
    }

    public void remove_task(String task) throws OperationsException {
        if(list.contains(task))
            list.remove(task);
        else
            throw new OperationsException("You can't remove not existed task");
    }

    public void mark_as_comleted(String task) throws OperationsException {
        if(list.contains(task))
        {
            list.remove(task);
            completedTasks.add(task);
        }
        else
            throw new OperationsException("You can't mark unavailable task");

    }

    public List<String> getCompletedTask() {
        return completedTasks;
    }
}
