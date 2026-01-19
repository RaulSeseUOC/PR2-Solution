package uoc.ds.pr.model;

import edu.uoc.ds.adt.sequential.LinkedList;
import uoc.ds.pr.TaskStatus;

public class Task {
    private String taskId;
    private String description;
    private Project project;
    private TaskStatus status;
    private LinkedList<Operator> rejectingOperators;
    private Operator assignedOperator;

    public Task(String taskId, String description, Project project) {
        setTaskId(taskId);
        setDescription(description);
        setProject(project);
        status = TaskStatus.REGISTERED;
        rejectingOperators = new LinkedList();
    }


    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public void update(String description, Project project) {
        setDescription(description);
        setProject(project);
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void addRejectingOperator(Operator operator) {
        rejectingOperators.insertEnd(operator);
    }

    public int numRejectingOperators() {
        return rejectingOperators.size();
    }

    public void setOperator(Operator operator) {
        this.assignedOperator = operator;
    }

    public Operator getOperator() {
        return assignedOperator;
    }
}
