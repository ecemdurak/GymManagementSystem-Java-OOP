import java.util.ArrayList;

public class GymManager {

    private ArrayList<Member> members = new ArrayList<>();

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Üye eklendi");
    }

    public void listMembers() {
        for (Member m : members) {
            m.showMemberType(); // polymorphism
        }
    }
}
