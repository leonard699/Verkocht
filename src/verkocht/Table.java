// von Benni
package verkocht;

public class Table extends Structure {
    // Grundstatus eines Tisches: gruen = alles in Ordnung, rot = Aktion noetig.
    public enum Status {
        GRUEN, ROT
    }

    // Nur ein roter Tisch wird konkretisiert: Was ist am Tisch zu tun?
    public enum Detail {
        BESTELLUNG("Bestellung"),
        ESSEN("Essen"),
        ABRAEUMEN("Abräumen");

        private final String label;

        Detail(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    // Auf dem Tisch ist Platz für ein Gericht.
    private Meal meal;
    private Status status = Status.GRUEN;
    private Detail detail;

    public Table(int x, int y) {
        super(x, y);
    }

    public Status getStatus() {
        return status;
    }

    // Wird der Tisch wieder gruen, entfaellt die Konkretisierung.
    public void setStatus(Status status) {
        if (status == null) {
            return;
        }

        this.status = status;
        if (status == Status.GRUEN) {
            detail = null;
        }
    }

    public Detail getDetail() {
        return detail;
    }

    // Konkretisieren ist nur moeglich, wenn der Tisch rot ist.
    public boolean setDetail(Detail detail) {
        if (detail == null || status != Status.ROT) {
            return false;
        }

        this.detail = detail;
        return true;
    }

    public boolean isRed() {
        return status == Status.ROT;
    }

    public boolean placeMeal(Meal dish) {
        if (dish == null || meal != null) {
            return false;
        }

        meal = dish;
        return true;
    }

    public Meal takeMeal() {
        // Gericht kurz merken, damit wir den Tisch leeren und es zurückgeben können.
        Meal takenMeal = meal;
        meal = null;
        return takenMeal;
    }
}
