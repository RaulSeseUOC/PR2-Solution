package uoc.ds.pr;

import uoc.ds.pr.model.Coordinator;
import uoc.ds.pr.model.Operator;
import uoc.ds.pr.model.Project;
import uoc.ds.pr.model.Task;

public class ComputerProjectsHelperImpl implements ComputerProjectsHelper {
    private ComputerProjectsPR2Impl computerProjects;

    public ComputerProjectsHelperImpl(ComputerProjectsPR2Impl computerProjects) {
        this.computerProjects = computerProjects;
    }

    @Override
    public Operator getOperator(String id) {
        return computerProjects.memberRepository.getOperators().getOperator(id);
    }

    @Override
    public int numOperators() {
        return computerProjects.memberRepository.getOperators().numOperators();
    }


    @Override
    public Coordinator getCoordinator(String id) {
        return computerProjects.memberRepository.getCoordinators().getCoordinator(id);
    }

    @Override
    public int numCoordinators() {
        return computerProjects.memberRepository.getCoordinators().numCoordinators();
    }

    @Override
    public Project getProject(String id) {
        return computerProjects.projectRepository.getProject(id);
    }

    @Override
    public int numProjects() {
        return computerProjects.projectRepository.numProjects();
    }

    @Override
    public int numProjectsByCoordinator(String coordId) {
        Coordinator coordinator = computerProjects.memberRepository.getCoordinators().getCoordinator(coordId);
        return (coordinator!=null?coordinator.numProjects():0);
    }

    @Override
    public int numTasks() {
        return computerProjects.taskRepository.numTasks();
    }

    @Override
    public int numTasksByProject(String projectId) {
        return computerProjects.projectRepository.numTasksByProject(projectId);
    }

    @Override
    public int numAssignedTasksByOperator(String operatorId) {
        return computerProjects.memberRepository.getOperators().numAssignedTasks(operatorId);
    }

    @Override
    public int numAcceptedTasksByOperator(String operatorId) {
        return computerProjects.memberRepository.getOperators().numAcceptedTasks(operatorId);
    }

    @Override
    public  int numCompletedTasksByOperator(String operatorId) {
        return computerProjects.memberRepository.getOperators().numCompletedTasks(operatorId);
    }

    @Override
    public int numRejectedTasksByOperator(String operatorId){
        return computerProjects.memberRepository.getOperators().numRejectedTasks(operatorId);
    }

    @Override
    public int numRejectingOperatorsByTask(String taskId) {
        return computerProjects.taskRepository.numRejectingOperators(taskId);
    }


    @Override
    public Task getTask(String taskId) {
        return computerProjects.taskRepository.getTask(taskId);
    }


}
