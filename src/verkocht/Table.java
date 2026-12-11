// von Benni
package verkocht;

import java.util.Random;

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
    private boolean orderCreated = false;
    private static final Random RANDOM = new Random();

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

    // Erstellt eine Bestellung für diesen Tisch, wenn er auf "Bestellung" steht.
    // Jeder Tisch bestellt nur einmal.
    public boolean order() {
        if (orderCreated || status != Status.ROT || detail != Detail.BESTELLUNG) {
            return false;
        }
        if (Verkocht.meals.isEmpty()) {
            return false;
        }

        Meal dish = Verkocht.meals.get(RANDOM.nextInt(Verkocht.meals.size()));

        Verkocht.orders.add(new Order(Verkocht.orders.size() + 1, dish, this));
        orderCreated = true;
        // Nach der Bestellung wartet der Tisch auf das Essen.
        setDetail(Detail.ESSEN);

        System.out.println("Neue Bestellung an Tisch " + getXCord() + "," + getYCord()
            + ": " + dish.getName());
        return true;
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
