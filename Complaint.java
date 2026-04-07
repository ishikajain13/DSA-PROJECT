class Complaint {
    String id;
    String text;
    String category;
    int basePriority;
    String department;

    long createdTime;
    int repeatCount;

    String status;
    String assignedAgentId;

    Complaint(String id, String text, String category, int basePriority, String dept) {
        this.id = id;
        this.text = text;
        this.category = category;
        this.basePriority = basePriority;
        this.department = dept;

        this.createdTime = System.currentTimeMillis(); // auto set
        this.repeatCount = 0;

        this.status = "waiting"; // default
        this.assignedAgentId = null;
    }
}

