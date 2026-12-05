package Task2;

import java.time.LocalDate;
import java.util.Objects;

public class TheaterTicket extends Ticket {
    private final int row;
    private final int seat;

    public TheaterTicket(String number, String name, double price, LocalDate date,
                         int row, int seat) {
        super(number, name, price, date);
        this.row = row;
        this.seat = seat;
    }

    // Места в первых трёх рядах дороже на 50%.
    @Override
    public double calculateFinalPrice() {
        return row <= 3 ? getPrice() * 1.5 : getPrice();
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", ряд: " + row + ", место: " + seat;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        TheaterTicket that = (TheaterTicket) o;
        return row == that.row && seat == that.seat;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), row, seat);
    }
}
