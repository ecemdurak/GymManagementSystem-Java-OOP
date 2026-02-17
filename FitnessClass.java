public class FitnessClass {
    private String name;
    private int capacity;
    private int enrolled = 0;

    public FitnessClass(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public void enroll() throws CapacityFullException {
        if (enrolled >= capacity) {
            throw new CapacityFullException("Kontenjan dolu!");
        }
        enrolled++;
    }
}
