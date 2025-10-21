package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.Schedule;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.ShuttleOperator;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleFactoryTest {

    @Test
    void createSchedule_success() {
        // Sample data
        Shuttle shuttle = new Shuttle.Builder().build(); // assuming default constructor
        ShuttleOperator operator = new ShuttleOperator.Builder().build(); // assuming default constructor
        String origin = "Cape Town";
        String destination = "Stellenbosch";
        LocalDateTime departureTime = LocalDateTime.of(2025, 10, 8, 8, 0);
        LocalDateTime arrivalTime = LocalDateTime.of(2025, 10, 8, 9, 0);
        int availableSeats = 20;

        // Create Schedule using factory
        Schedule schedule = ScheduleFactory.createSchedule(shuttle, operator, origin, destination, departureTime, arrivalTime, availableSeats);

        // Assertions
        assertNotNull(schedule);
        assertEquals(origin, schedule.getOrigin());
        assertEquals(destination, schedule.getDestination());
        assertEquals(departureTime, schedule.getDepartureTime());
        assertEquals(arrivalTime, schedule.getArrivalTime());
        assertEquals(availableSeats, schedule.getAvailableSeats());
    }

    @Test
    void createSchedule_nullInputs_returnsNull() {
        Schedule schedule = ScheduleFactory.createSchedule(null, null, null, null, null, null, 0);
        assertNull(schedule);
    }

    @Test
    void createSchedule_arrivalBeforeDeparture_returnsNull() {
        Shuttle shuttle = new Shuttle.Builder().build();
        ShuttleOperator operator = new ShuttleOperator.Builder().build();
        LocalDateTime departureTime = LocalDateTime.of(2025, 10, 8, 10, 0);
        LocalDateTime arrivalTime = LocalDateTime.of(2025, 10, 8, 9, 0);

        Schedule schedule = ScheduleFactory.createSchedule(shuttle, operator, "A", "B", departureTime, arrivalTime, 10);
        assertNull(schedule);
    }

    @Test
    void copySchedule_success() {
        Shuttle shuttle = new Shuttle.Builder().build();
        ShuttleOperator operator = new ShuttleOperator.Builder().build();
        Schedule original = new Schedule.Builder()
                .setOrigin("A")
                .setDestination("B")
                .setDepartureTime(LocalDateTime.of(2025, 10, 8, 8, 0))
                .setArrivalTime(LocalDateTime.of(2025, 10, 8, 9, 0))
                .setAvailableSeats(10)
                .build();

        ScheduleFactory factory = new ScheduleFactory();
        Schedule copy = factory.copy(original);

        assertNotNull(copy);
        assertEquals(original.getOrigin(), copy.getOrigin());
        assertEquals(original.getDestination(), copy.getDestination());
        assertEquals(original.getDepartureTime(), copy.getDepartureTime());
        assertEquals(original.getArrivalTime(), copy.getArrivalTime());
        assertEquals(original.getAvailableSeats(), copy.getAvailableSeats());
    }
}
