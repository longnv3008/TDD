package todo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import javax.management.OperationsException;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TodoTest {
    @BeforeEach
    public void clean_list_of_task(){
        Todo todo = new Todo();
        todo.clearTaskList();
    }
    @Test
    public void should_add_new_task_to_task_list(){
        Todo todo = new Todo();
        String task = "Go to school";
        todo.add_task(task);

        List<String> lstTasks = todo.getAll();

        //Assert
        assertThat(lstTasks, contains("Go to school"));
    }

    @Test
    public void should_return_exception_after_add_duplicate_task(){
        Todo todo = new Todo();
        String task = "Go to school";
        todo.add_task(task);
        Exception ex = assertThrows(IllegalArgumentException.class, ()-> todo.add_task(task));
        assertThat(ex.getMessage(), equalTo("You can't add duplicate task"));
    }

    @Test
    public void should_return_exception_after_add_task_with_invalid_characters()
    {
        Todo todo = new Todo();
        String task = "Go to & school $";
        Exception ex = assertThrows(IllegalArgumentException.class, ()-> todo.add_task(task));
        assertThat(ex.getMessage(), equalTo("Task name include not allowed characters"));
    }

    @Test
    public void should_remove_all_space_at_start_and_end_of_task(){
        Todo todo = new Todo();
        String task = "     Go to school     ";
        todo.add_task(task);
        assertThat(todo.getAll(), contains("Go to school"));
    }

    @Test
    @Tag("remove")
    public void should_throw_exception_if_remove_not_existed_task(){
        Todo todo = new Todo();
        String task = "Go to school";
        Exception ex = assertThrows(OperationsException.class, ()->todo.remove_task(task));
        assertThat(ex.getMessage(), equalTo("You can't remove not existed task"));
    }

    @Test
    @Tag("remove")
    public void should_remove_existed_task_from_task_list() throws OperationsException {
        Todo todo = new Todo();
        String task = "Go to school";
        todo.add_task(task);
        todo.remove_task(task);
        assertThat(todo.getAll(), hasSize(0));
    }

    @Test
    public void task_should_be_marked_to_completed_from_task_list() throws OperationsException {
        Todo todo = new Todo();
        String task = "Go to school";
        todo.add_task(task);

        todo.mark_as_comleted(task);

        assertThat(todo.getAll(), hasSize(0));
        assertThat(todo.getCompletedTask(), contains(task));
    }

    @Test
    public void should_show_exception_after_mark_not_exist_task_to_completed()
    {
        Todo todo = new Todo();
        String task = "Go to school";

        Exception ex = assertThrows(OperationsException.class, ()-> todo.mark_as_comleted(task));
        assertThat(ex.getMessage(), equalTo("You can't mark unavailable task"));
    }
}
