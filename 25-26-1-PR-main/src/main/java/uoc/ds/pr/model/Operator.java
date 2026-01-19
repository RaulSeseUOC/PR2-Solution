package uoc.ds.pr.model;

import edu.uoc.ds.adt.helpers.KeyValue;
import edu.uoc.ds.adt.sequential.Container;
import edu.uoc.ds.adt.sequential.LinkedList;
import edu.uoc.ds.traversal.Iterator;
import uoc.ds.pr.TaskStatus;
import uoc.ds.pr.repository.storage.LinkedListStorage;
import uoc.ds.pr.util.DSArray;
import uoc.ds.pr.util.QueueLinkedList;

public class Operator extends Member {

    private LinkedList<KeyValue<String, Task>> assignedTasks;
    private QueueLinkedList<Task> acceptedTasks;
    private LinkedList<Task> completedTasks;
    private LinkedList<Task> rejectedTasks;

    public Operator(String id, String name, String surname, String address) {
        super(id, name, surname, address);
        assignedTasks = new LinkedList<>();
        acceptedTasks = new QueueLinkedList<>();
        completedTasks = new LinkedList<>();
        rejectedTasks =  new LinkedList<>();
    }

    public void addAssignedTask(Task task) {
        assignedTasks.insertEnd(new KeyValue<>(task.getTaskId(), task));
    }

    public int numAssignedTasks() {
        return assignedTasks.size();
    }

    public LinkedList<KeyValue<String, Task>> getAssignedTasks() {
        return assignedTasks;
    }

    public void addAcceptedTasks(Task task) {
        acceptedTasks.add(task);
    }

    public int numAcceptedTasks() {
        return acceptedTasks.size();
    }

    public int numCompletedTasks() {
        return completedTasks.size();
    }


    public boolean hasAcceptedTasks() {
        return numAcceptedTasks() > 0;
    }

    public void doTask() {
        Task task = acceptedTasks.poll();
        task.setStatus(TaskStatus.COMPLETED);
        completedTasks.insertEnd(task);
    }

    public boolean hasAssignedTasks() {
        return numAssignedTasks() > 0;
    }

    public int numRejectedTasks() {
        return rejectedTasks.size();
    }


    public void addRejectedTask(Task task) {
        rejectedTasks.insertEnd(task);
    }

    public LinkedList<Task> getAllDoneTasks() {
        return completedTasks;
    }

    public boolean hasCompletedTasks() {
        return numCompletedTasks() > 0;
    }

    public boolean hasRejectedTasks() {
        return numRejectedTasks() > 0;
    }

    public LinkedList<Task> getRejectedTasks() {
        return rejectedTasks;
    }
}
