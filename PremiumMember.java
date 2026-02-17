public class PremiumMember extends Member implements Notifiable {

    public PremiumMember(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public void showMemberType() {
        System.out.println("Premium Üye");
    }

    @Override
    public void notifyUser(String message) {
        System.out.println("Bildirim: " + message);
    }
}
