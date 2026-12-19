import java.util.ArrayList;

class Member {
    String name; 
    String plan;

    Member(String name, String plan) {
        this.name = name;
        this.plan = plan;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Member> members = new ArrayList<>();

        members.add(new Member("Savita", "Monthly"));
        members.add(new Member("Rahul", "Yearly"));

        System.out.println("--- Gym Members ---");
        for (Member m : members) {
            System.out.println(m.name + " - " + m.plan);
        }
    }
}
