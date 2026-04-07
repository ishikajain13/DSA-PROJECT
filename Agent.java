class Agent {
    String id, department;
    boolean available = true;
    String currentComplaintId = null;

    Agent(String id, String department) {
        this.id = id;
        this.department = department;
    }
}
