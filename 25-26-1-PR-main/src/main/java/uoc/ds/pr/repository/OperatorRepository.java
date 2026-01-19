package uoc.ds.pr.repository;

import edu.uoc.ds.adt.helpers.KeyValue;
import edu.uoc.ds.adt.sequential.LinkedList;
import edu.uoc.ds.exceptions.InvalidPositionException;
import edu.uoc.ds.traversal.Iterator;
import uoc.ds.pr.ComputerProjects;
import uoc.ds.pr.TaskStatus;
import uoc.ds.pr.exceptions.OperatorNotFoundException;
import uoc.ds.pr.exceptions.TaskNotAssignedToOperatorException;
import uoc.ds.pr.model.Operator;
import uoc.ds.pr.model.Task;
import uoc.ds.pr.repository.storage.DSArrayStorage;

public class OperatorRepository extends AbstractRepository<Operator> {
    private Operator mostActiveOperator;
    private Operator mostRejectingOperator;

    public OperatorRepository() {
        super(new DSArrayStorage<>(ComputerProjects.MAX_NUM_OPERATORS));
    }

    public void addOperator(String id, String name, String surname, String address) {
        addElement(id,
                key -> new Operator(key, name, surname, address),
                (op, data) -> ((Operator) op).update(name, surname, address)
        );
    }

    public Operator getOperator(String id) {
        return getElement(id);
    }

    public Operator getOperatorOrThrow(String id) throws OperatorNotFoundException {
        return getElementOrThrow(id, OperatorNotFoundException::new);
    }

    public int numOperators() {
        return numElements();
    }

    public void addTask(Operator operator, Task task) {
        operator.addAssignedTask(task);
    }


    public void acceptTaskByOperator(Operator operator, String taskId) throws TaskNotAssignedToOperatorException {
        TaskRepository taskRepository = new TaskRepository(operator.getAssignedTasks());

        Task task = taskRepository.getTask(taskId);

        if (task == null) {
            throw new TaskNotAssignedToOperatorException();
        } else {
            taskRepository.removeElement(taskId);
            task.setStatus(TaskStatus.ACCEPTED);
            operator.addAcceptedTasks(task);
            task.setOperator(operator);
        }

    }

    public int numAssignedTasks(String operatorId) {
        Operator operator = getOperator(operatorId);
        return (operator != null) ? operator.numAssignedTasks() : 0;
    }

    public int numAcceptedTasks(String operatorId) {
        Operator operator = getOperator(operatorId);
        return (operator != null) ? operator.numAcceptedTasks() : 0;
    }

    public void doTask(Operator operator) {
        operator.doTask();
        updateMostActiveOperator(operator);
    }

    public int numCompletedTasks(String operatorId) {
        Operator operator = getOperator(operatorId);
        return (operator != null) ? operator.numCompletedTasks() : 0;
    }

    public int numRejectedTasks(String operatorId) {
        Operator operator = getOperator(operatorId);
        return (operator != null) ? operator.numRejectedTasks() : 0;
    }

    public void rejectTaskByOperator(Operator operator, Task task) {
        TaskRepository taskRepository = new TaskRepository(operator.getAssignedTasks());

        taskRepository.removeElement(task.getTaskId());
        task.setStatus(TaskStatus.REJECTED);
        operator.addRejectedTask(task);

        task.addRejectingOperator(operator);
        updateMostRejectingOperator(operator);
    }

    public Iterator<Task> iteratorAssignedTasks(Operator operator) {
        Iterator<KeyValue<String, Task>> assignedTasksIt = operator.getAssignedTasks().values();
        return new Iterator<Task>() {
            @Override
            public boolean hasNext() {
                return assignedTasksIt.hasNext();
            }

            @Override
            public Task next() throws InvalidPositionException {
                return assignedTasksIt.next().getValue();
            }
        };
    }

    public Iterator<Task> iteratorAllDoneTasks(Operator operator) {
        Iterator<Task> it = operator.getAllDoneTasks().values();
        return it;
    }

    public Iterator<Task> iteratorRejectedTasks(Operator operator) {
        Iterator<Task> it = operator.getRejectedTasks().values();
        return it;
    }

    public Operator mostActiveOperator() {
        return mostActiveOperator;
    }

    public Operator getMostRejectingOperator() {
        return mostRejectingOperator;
    }

    public void updateMostActiveOperator(Operator operator) {
        if (mostActiveOperator == null) {
            mostActiveOperator = operator;
        } else if (operator.numCompletedTasks() > mostActiveOperator.numCompletedTasks())
            mostActiveOperator = operator;
    }

    public void updateMostRejectingOperator(Operator operator) {
        if (mostRejectingOperator == null) {
            mostRejectingOperator = operator;
        } else if (operator.numRejectedTasks() > mostRejectingOperator.numRejectedTasks())
            mostRejectingOperator = operator;
    }
}
