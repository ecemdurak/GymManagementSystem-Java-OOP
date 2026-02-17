public class Main {
    public static void main(String[] args) {

        // JDBC bağlantısı (mock)
        DatabaseConnectionManager.connect();

        GymManager manager = new GymManager();

        Member m1 = new BasicMember(1, "Ali", "ali@mail.com");
        Member m2 = new PremiumMember(2, "Ayşe", "ayse@mail.com");

        manager.addMember(m1);
        manager.addMember(m2);

        manager.listMembers();

        // JDBC bağlantısı kapatma
        DatabaseConnectionManager.disconnect();
    }
}
