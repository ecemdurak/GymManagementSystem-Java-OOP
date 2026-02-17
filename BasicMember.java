public class BasicMember extends Member {

    public BasicMember(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public void showMemberType() {
        System.out.println("Basic Üye");
    }
}
