public abstract class Member {
    protected int id;
    protected String name;
    protected String email;

    public Member(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public abstract void showMemberType();
}
