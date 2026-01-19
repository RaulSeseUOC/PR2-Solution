package uoc.ds.pr.model;

import edu.uoc.ds.adt.helpers.KeyValue;
import edu.uoc.ds.adt.sequential.LinkedList;

public class Project {
    private String id;
    private String name;
    private Coordinator coordinator;
    private LinkedList<KeyValue<String, Task>> tasks;

    public Project(String id, String name, Coordinator coordinator) {
        setId(id);
        setName(name);
        setCoordinator(coordinator);
        tasks = new LinkedList<>();
    }

    public void update(String name, Coordinator coordinator) {
        setName(name);
        setCoordinator(coordinator);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Coordinator getCoordinator() {
        return coordinator;
    }

    public void setCoordinator(Coordinator coordinator) {
        this.coordinator = coordinator;
    }

    public void addTask(Task task) {
        tasks.insertEnd(new KeyValue<>(task.getTaskId(), task));
    }

    public int numTasks() {
        return tasks.size();
    }
}
