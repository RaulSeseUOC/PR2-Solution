package uoc.ds.pr.repository;

import edu.uoc.ds.adt.sequential.LinkedList;
import uoc.ds.pr.ComputerProjects;
import uoc.ds.pr.exceptions.CoordinatorNotFoundException;
import uoc.ds.pr.exceptions.OperatorNotFoundException;
import uoc.ds.pr.exceptions.ProjectNotFoundException;
import uoc.ds.pr.model.Coordinator;
import uoc.ds.pr.model.Operator;
import uoc.ds.pr.model.Project;
import uoc.ds.pr.model.Task;
import uoc.ds.pr.repository.storage.DSArrayStorage;
import uoc.ds.pr.repository.storage.LinkedListStorage;

public class ProjectRepository extends AbstractRepository<Project> {

    public ProjectRepository() {
        this(new LinkedListStorage<>());
    }

    public ProjectRepository(LinkedListStorage<Project> storage) {
        super(storage);
    }

    public ProjectRepository(LinkedList linkedList) {
        this(new LinkedListStorage<>(linkedList));
    }

    public Project addProject(String id, String name, Coordinator coordinator) {
        return addElement(id,
                key -> new Project(key, name, coordinator),
                (proj, data) -> ((Project) proj).update(name, coordinator)
        );
    }

    public Project getProject(String id) {
        return getElement(id);
    }

    public Project getProjectOrThrow(String id) throws ProjectNotFoundException {
        return getElementOrThrow(id, ProjectNotFoundException::new);
    }

    public int numProjects() {
        return numElements();
    }

    public void addTask(Project project, Task task) {
        project.addTask(task);
    }

    public int numTasksByProject(String projectId) {
        Project project = getProject(projectId);
        return (project!=null?project.numTasks():0);
    }
}
