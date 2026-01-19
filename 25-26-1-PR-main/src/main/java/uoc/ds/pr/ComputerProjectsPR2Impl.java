package uoc.ds.pr;

import edu.uoc.ds.traversal.Iterator;
import uoc.ds.pr.exceptions.*;
import uoc.ds.pr.model.Coordinator;
import uoc.ds.pr.model.Operator;
import uoc.ds.pr.model.Project;
import uoc.ds.pr.model.Task;
import uoc.ds.pr.repository.*;


public class ComputerProjectsPR2Impl implements ComputerProjects {
    protected TaskRepository taskRepository;
    protected MemberRepository memberRepository;
    protected ProjectRepository projectRepository;


    public ComputerProjectsPR2Impl() {
        memberRepository = new MemberRepository();
        projectRepository = new ProjectRepository();
        taskRepository = new TaskRepository();

    }

    @Override
    public void addOperator(String entityId, String name, String surname, String address) {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        operatorRepository.addOperator(entityId, name, surname, address);
    }

    @Override
    public void addCoordinator(String coordinatorId, String name, String surname, String address) {
        CoordinatorRepository coordinatorRepository = memberRepository.getCoordinators();
        coordinatorRepository.addCoordinator(coordinatorId, name, surname, address);
    }

    @Override
    public void addProject(String projectId, String name, String coordinatorId) {
        CoordinatorRepository coordinatorRepository = memberRepository.getCoordinators();
        Coordinator coordinator = coordinatorRepository.getCoordinator(coordinatorId);


        Project project = projectRepository.getProject(projectId);
        if (project == null) {
            project = projectRepository.addProject(projectId, name, coordinator);
            coordinatorRepository.addProject(coordinator, project);
        }
        else {
            if (project.getCoordinator().getId().equals(coordinatorId)) {
                project.setName(name);
            }
            else {
                Coordinator prevCoordinator = project.getCoordinator();
                coordinatorRepository.deleteProject(prevCoordinator, project);
                coordinatorRepository.addProject(coordinator, project);
            }
        }

    }

    @Override
    public void registerTaskInProject(String taskId, String projectId, String description) throws ProjectNotFoundException {
        Project project = projectRepository.getProjectOrThrow(projectId);

        Task task = taskRepository.addTask(taskId, description, project);
        projectRepository.addTask(project, task);
    }

    @Override
    public void assignTaskToOperatorTest(String operatorId, String taskId) throws OperatorNotFoundException, TaskNotFoundException, TaskAlreadyAssignedException {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        Operator operator = operatorRepository.getOperatorOrThrow(operatorId);

        Task task = taskRepository.getTasktOrThrow(taskId);
        if (task.getStatus()==TaskStatus.ASSIGNED || task.getStatus()==TaskStatus.COMPLETED) {
            throw new TaskAlreadyAssignedException();
        }
        task.setStatus(TaskStatus.ASSIGNED);

        operatorRepository.addTask(operator, task);
    }


    @Override
    public void acceptTaskByOperator(String operatorId, String taskId) throws OperatorNotFoundException, TaskNotAssignedToOperatorException {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        Operator operator = operatorRepository.getOperatorOrThrow(operatorId);

        operatorRepository.acceptTaskByOperator(operator, taskId);
    }

    @Override
    public void doTaskByOperator(String operatorId) throws OperatorNotFoundException, NoAcceptedTasksException {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        Operator operator = operatorRepository.getOperatorOrThrow(operatorId);
        if (!operator.hasAcceptedTasks()) {
            throw new NoAcceptedTasksException();
        }
        operatorRepository.doTask(operator);
    }


    @Override
    public void rejectTaskByOperator(String operatorId, String taskId) throws OperatorNotFoundException, TaskNotAssignedToOperatorException, NoAssignedTasksException {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        Operator operator = operatorRepository.getOperatorOrThrow(operatorId);

        if (!operator.hasAssignedTasks()) {
            throw new NoAssignedTasksException();
        }

        TaskRepository taskRepository = new TaskRepository(operator.getAssignedTasks());
        Task task = null;
        try {
            task = taskRepository.getTasktOrThrow(taskId);
            operatorRepository.rejectTaskByOperator(operator, task);
        }
        catch (TaskNotFoundException e) {
            throw new TaskNotAssignedToOperatorException();
        }
    }

    @Override
    public Iterator<Task> getAssignedTasksToOperator(String operatorId) throws OperatorNotFoundException, NoAssignedTasksException {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        Operator operator = operatorRepository.getOperatorOrThrow(operatorId);

        if (!operator.hasAssignedTasks()) {
            throw new NoAssignedTasksException();
        }
         return operatorRepository.iteratorAssignedTasks(operator);
    }

    public Iterator<Task> getAllDoneTasksByOperator(String operatorId) throws OperatorNotFoundException, NoCompletedTasksException {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        Operator operator = operatorRepository.getOperatorOrThrow(operatorId);

        if (!operator.hasCompletedTasks()) {
            throw new NoCompletedTasksException();
        }
        return operatorRepository.iteratorAllDoneTasks(operator);
    }

    public Iterator<Task> getRejectedTasksByOperator(String operatorId) throws OperatorNotFoundException, NoRejectedTasksException {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        Operator operator = operatorRepository.getOperatorOrThrow(operatorId);

        if (!operator.hasRejectedTasks()) {
            throw new NoRejectedTasksException();
        }
        return operatorRepository.iteratorRejectedTasks(operator);
    }

    @Override
    public Operator getOperatorWorksTheMost() throws OperatorNotFoundException {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        Operator mostActiveOperator = operatorRepository.mostActiveOperator();
        if (mostActiveOperator == null) throw new OperatorNotFoundException();
        return mostActiveOperator;
    }

    @Override
    public Operator getOperatorRejectsTheMost() throws OperatorNotFoundException {
        OperatorRepository operatorRepository = memberRepository.getOperators();
        Operator mostRejectingOperator = operatorRepository.getMostRejectingOperator();
        if (mostRejectingOperator == null) throw new OperatorNotFoundException();
        return mostRejectingOperator;
    }

    @Override
    public ComputerProjectsHelper getComputerProjectsHelper() {
        return new ComputerProjectsHelperImpl(this);
    }
}