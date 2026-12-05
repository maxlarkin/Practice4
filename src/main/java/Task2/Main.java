package Task2;

import java.time.LocalDate;

/**
 * Расчётные формулы:
 * <ul>
 *   <li>TrainTicket: купе дороже плацкарта на 20% (price * 1.2);</li>
 *   <li>AirTicket: каждый килограмм багажа стоит 500 руб. (price + baggageKg * 500);</li>
 *   <li>TheaterTicket: первые три ряда дороже на 50% (price * 1.5).</li>
 * </ul>
 */
public class Main {
    public static void main(String[] args) {
        Ticket[] tickets = {
                new TrainTicket("T-101", "Иванов И.И.", 2000, LocalDate.of(2026, 12, 10), 5, true),
                new AirTicket("A-202", "Петров П.П.", 8000, LocalDate.of(2026, 12, 11), "SU-123", 10),
                new TheaterTicket("H-303", "Сидорова А.А.", 1500, LocalDate.of(2026, 12, 12), 2, 7)
        };

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }
}
