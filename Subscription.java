import java.time.LocalDate;

public class Subscription {
    private String type;
    private LocalDate endDate;

    public Subscription(String type, LocalDate endDate) {
        this.type = type;
        this.endDate = endDate;
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(endDate);
    }

    public String getType() {
        return type;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
}
