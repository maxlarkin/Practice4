package Task2;

import java.time.LocalDate;
import java.util.Objects;

public class AirTicket extends Ticket {
    private final String flightNumber;
    private final int baggageKg;

    public AirTicket(String number, String name, double price, LocalDate date,
                     String flightNumber, int baggageKg) {
        super(number, name, price, date);
        this.flightNumber = flightNumber;
        this.baggageKg = baggageKg;
    }

    // Каждый килограмм багажа стоит 500 руб.
    @Override
    public double calculateFinalPrice() {
        return getPrice() + baggageKg * 500;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", рейс: " + flightNumber + ", багаж: " + baggageKg + " кг";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        AirTicket that = (AirTicket) o;
        return baggageKg == that.baggageKg && flightNumber.equals(that.flightNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), flightNumber, baggageKg);
    }
}
