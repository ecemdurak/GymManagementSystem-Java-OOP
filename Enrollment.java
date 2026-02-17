import java.time.LocalDate;

public class Enrollment {
    private Member member;
    private FitnessClass fitnessClass;
    private LocalDate enrollDate;

    public Enrollment(Member member, FitnessClass fitnessClass) {
        this.member = member;
        this.fitnessClass = fitnessClass;
        this.enrollDate = LocalDate.now();
    }

    public Member getMember() {
        return member;
    }

    public FitnessClass getFitnessClass() {
        return fitnessClass;
    }

    public LocalDate getEnrollDate() {
        return enrollDate;
    }
}
