package uoc.ds.pr.repository;

import uoc.ds.pr.ComputerProjects;
import uoc.ds.pr.exceptions.CoordinatorNotFoundException;
import uoc.ds.pr.model.Coordinator;
import uoc.ds.pr.model.Project;
import uoc.ds.pr.repository.storage.DSArrayStorage;

public class CoordinatorRepository extends AbstractRepository<Coordinator> {

    public CoordinatorRepository() {
        super(new DSArrayStorage<>(ComputerProjects.MAX_NUM_COORDINATORS));
    }

    public void addCoordinator(String id, String name, String surname, String address) {
        addElement(
                id,
                key -> new Coordinator(key, name, surname, address),
                (coord, data) -> ((Coordinator) coord).update(name, surname, address)
        );
    }

    public Coordinator getCoordinator(String id) {
        return getElement(id);
    }

    public Coordinator getCoordinatorOrThrow(String id) throws CoordinatorNotFoundException {
        return getElementOrThrow(id, CoordinatorNotFoundException::new);
    }

    public int numCoordinators() {
        return numElements();
    }

    public void addProject(Coordinator coordinator, Project project) {
        coordinator.addProject(project);
    }

    public void deleteProject(Coordinator coordinator, Project project) {
        ProjectRepository projectRepository = new ProjectRepository(coordinator.getProjects());
        projectRepository.removeElement(project.getId());
    }
}
