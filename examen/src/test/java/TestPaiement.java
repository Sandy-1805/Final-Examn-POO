import java.time.Instant;
import java.util.List;

public class TestPaiement {
    public static List<Fee> getLateFees(List<Fee> fees, Instant t) {
        Instant now = Instant.now();
        return fees.stream()
                .filter(fee -> fee.getDeadline().isBefore(now))
                .toList();
    }

    public static double getTotalMissingFees(List<Fee> fees, Instant t) {
        return fees.stream()
                .filter(fee -> fee.getDeadline().isBefore(t))
                .sum();
    }

    //calcul et retourne le montant total payé par un étudiant à un instant t
    public static double getTotalPaidByStudent(Student student,List<Fee> fees, Instant t) {
        return fees.stream()
                .filter(fee -> fee.getMontantPaye() > 0)
                .sum();
    }
}
