package uoc.ds.pr.model;

import edu.uoc.ds.adt.helpers.KeyValue;
import edu.uoc.ds.adt.sequential.LinkedList;

public class Coordinator extends Member {
    LinkedList<KeyValue<String, Project>> projects;

    public Coordinator(String id, String name, String surname, String address) {
        super(id, name, surname, address);
        projects = new LinkedList<>();
    }

    public void addProject(Project project) {
        projects.insertEnd(new KeyValue<>(project.getId(), project));
    }

    public LinkedList<KeyValue<String, Project>>  getProjects() {
        return projects;
    }

    public int numProjects() {
        return projects.size();
    }
}
