package task4;

import java.time.LocalDate;
import java.util.Objects;

public class Ticket {
    private final String number;
    private final String name;
    private final double price;
    private final LocalDate date;

    public Ticket(String number, String name, double price, LocalDate date) {
        this.number = number;
        this.name = name;
        this.price = price;
        this.date = date;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return "Билет №" + number + ", " + name + ", дата: " + date + ", базовая цена: " + price + " руб.";
    }

    public double calculateFinalPrice() {
        return price;
    }

    @Override
    public String toString() {
        return getDescription() + ", итоговая цена: " + calculateFinalPrice() + " руб.";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ticket ticket = (Ticket) o;
        return Double.compare(price, ticket.price) == 0
                && number.equals(ticket.number)
                && name.equals(ticket.name)
                && date.equals(ticket.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, name, price, date);
    }
}
