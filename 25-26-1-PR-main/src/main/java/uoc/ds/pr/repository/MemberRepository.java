package uoc.ds.pr.repository;

public class MemberRepository {

    private final OperatorRepository operatorRepo;
    private final CoordinatorRepository coordinatorRepo;

    public MemberRepository() {
        this.operatorRepo = new OperatorRepository();
        this.coordinatorRepo = new CoordinatorRepository();
    }

    public OperatorRepository getOperators() {
        return operatorRepo;
    }

    public CoordinatorRepository getCoordinators() {
        return coordinatorRepo;
    }
}
