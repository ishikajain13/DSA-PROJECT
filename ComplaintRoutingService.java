import java.util.*;

class ComplaintRoutingService {

    Map<String, String> categoryMap = new HashMap<>();
    Map<String, Agent> agentsByDept = new HashMap<>();
    Map<String, Agent> agentsById = new HashMap<>();
    Map<String, Complaint> complaints = new HashMap<>();
    Map<String, PriorityQueue<Complaint>> queues = new HashMap<>();
    Map<String, Integer> basePriorityMap = new HashMap<>();

    int idCounter = 1;

    ComplaintRoutingService() {

        categoryMap.put("water", "Water Department");
        categoryMap.put("electricity", "Electricity Department");
        categoryMap.put("road", "Municipal Department");
        categoryMap.put("other", "General Support");

        basePriorityMap.put("water", 5);
        basePriorityMap.put("electricity", 4);
        basePriorityMap.put("road", 3);
        basePriorityMap.put("other", 2);

        addAgent("A1", "Water Department");
        addAgent("A2", "Electricity Department");
        addAgent("A3", "Municipal Department");
        addAgent("A4", "General Support");

        for (String dept : categoryMap.values()) {
            queues.put(dept,
                    new PriorityQueue<>((a, b) ->  getDynamicPriority(b) - getDynamicPriority(a)));
        }
    }
   public Set<String> getCategories() {
        return categoryMap.keySet();
    }

    void addAgent(String id, String dept) {
        Agent a = new Agent(id, dept);
        agentsByDept.put(dept, a);
        agentsById.put(id, a);
    }

    // SUBMIT
    void submit(String text, String category) {

        String dept = categoryMap.getOrDefault(category.toLowerCase(), "General Support");
        int basePriority = basePriorityMap.getOrDefault(category.toLowerCase(), 1);

        Complaint c = new Complaint(
                "C" + idCounter++, text, category, basePriority, dept
        );
        complaints.put(c.id, c);
        queues.get(dept).add(c);

        assign(dept);
    }

    // ASSIGN
    void assign(String dept) {
        Agent agent = agentsByDept.get(dept);

        if (!agent.available) return;

        PriorityQueue<Complaint> pq = queues.get(dept);
        if (pq.isEmpty()) return;

        Complaint c = pq.poll();

        c.status = "assigned";
        c.assignedAgentId = agent.id;

        agent.available = false;
        agent.currentComplaintId = c.id;
    }

    // RESOLVE
    void resolve(String agentId) {
        Agent agent = agentsById.get(agentId);

        if (agent == null || agent.currentComplaintId == null) return;

        Complaint c = complaints.get(agent.currentComplaintId);
        c.status = "resolved";

        agent.available = true;
        agent.currentComplaintId = null;

        assign(agent.department);
    }

    int getDynamicPriority(Complaint c) {
        long currentTime = System.currentTimeMillis();

        int timeBoost = (int)((currentTime - c.createdTime) / 1000); // seconds
        int repeatBoost = c.repeatCount * 2;

        return c.basePriority + timeBoost + repeatBoost;
    }

    // STATUS
    void showStatus() {
        int w = 0, a = 0, r = 0;

        for (Complaint c : complaints.values()) {
            if (c.status.equals("waiting")) w++;
            else if (c.status.equals("assigned")) a++;
            else r++;
        }

        System.out.println("Total: " + complaints.size());
        System.out.println("Waiting: " + w);
        System.out.println("Assigned: " + a);
        System.out.println("Resolved: " + r);
    }
}