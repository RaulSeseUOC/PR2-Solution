package uoc.ds.pr.repository;

import edu.uoc.ds.adt.sequential.LinkedList;
import uoc.ds.pr.exceptions.DSException;
import uoc.ds.pr.exceptions.ProjectNotFoundException;
import uoc.ds.pr.exceptions.TaskNotFoundException;
import uoc.ds.pr.model.Coordinator;
import uoc.ds.pr.model.Project;
import uoc.ds.pr.model.Task;
import uoc.ds.pr.repository.storage.LinkedListStorage;

public class TaskRepository extends AbstractRepository<Task> {

    public TaskRepository() {
        this(new LinkedListStorage<>());
    }

    public TaskRepository(LinkedListStorage<Task> storage) {
        super(storage);
    }

    public TaskRepository(LinkedList linkedList) {
        this(new LinkedListStorage<>(linkedList));
    }

    public Task addTask(String id, String description, Project project) {
        return addElement(id,
                key -> new Task(key, description, project),
                (task, data) -> ((Task) task).update(description, project)
        );
    }

    public Task getTask(String id) {
        return getElement(id);
    }

    public Task getTasktOrThrow(String id) throws TaskNotFoundException {
        return getElementOrThrow(id, TaskNotFoundException::new);
    }

    public int numTasks() {
        return numElements();
    }

    public int numRejectingOperators(String taskId) {
        Task task = getTask(taskId);

        return (task!=null?task.numRejectingOperators():0);
    }
}
