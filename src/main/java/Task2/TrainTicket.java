package Task2;

import java.time.LocalDate;
import java.util.Objects;

public class TrainTicket extends Ticket {
    private final int carNumber;
    private final boolean compartment;

    public TrainTicket(String number, String name, double price, LocalDate date,
                       int carNumber, boolean compartment) {
        super(number, name, price, date);
        this.carNumber = carNumber;
        this.compartment = compartment;
    }

    // Купе дороже плацкарта на 20%.
    @Override
    public double calculateFinalPrice() {
        return compartment ? getPrice() * 1.2 : getPrice();
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", вагон: " + carNumber
                + ", тип: " + (compartment ? "купе" : "плацкарт");
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        TrainTicket that = (TrainTicket) o;
        return carNumber == that.carNumber && compartment == that.compartment;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), carNumber, compartment);
    }
}
