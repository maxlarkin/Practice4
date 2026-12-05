package task4;

import java.time.LocalDate;

/**
 * Демонстрация полиморфизма для билетов.
 * Общая сумма рассчитывается как сумма итоговых цен всех билетов.
 * Для железнодорожного билета: купе стоит 120% от базовой цены.
 * Для авиабилета: к базовой цене добавляется 500 руб. за каждый килограмм багажа.
 * Для театрального билета: места в первых трёх рядах стоят 150% от базовой цены.
 */
public class Main {
    public static void main(String[] args) {
        Ticket[] tickets = {
                new TrainTicket("T-101", "Иванов И.И.", 2000, LocalDate.of(2026, 12, 10), 5, true),
                new TrainTicket("T-102", "Кузнецов К.К.", 1800, LocalDate.of(2026, 12, 10), 7, false),
                new AirTicket("A-201", "Петров П.П.", 8000, LocalDate.of(2026, 12, 11), "SU-123", 10),
                new AirTicket("A-202", "Смирнова С.С.", 7500, LocalDate.of(2026, 12, 12), "SU-456", 5),
                new TheaterTicket("H-301", "Сидорова А.А.", 1500, LocalDate.of(2026, 12, 12), 2, 7),
                new TheaterTicket("H-302", "Орлова О.О.", 1200, LocalDate.of(2026, 12, 13), 8, 15)
        };

        double total = 0;
        for (Ticket ticket : tickets) {
            double finalPrice = ticket.calculateFinalPrice();
            total += finalPrice;
            System.out.println(ticket);
        }

        System.out.printf("Общая стоимость всех билетов: %.2f руб.%n", total);
    }
}
