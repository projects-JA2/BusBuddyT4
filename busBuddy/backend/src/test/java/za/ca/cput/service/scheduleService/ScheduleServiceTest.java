package za.ca.cput.service.scheduleService;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ca.cput.domain.Schedule;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.ShuttleOperator;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ScheduleServiceTest {

    @Autowired
    private ScheduleService scheduleService;

    private static Long scheduleId;

    @Test
    @Order(1)
    void createSchedule() {
        Shuttle shuttle = new Shuttle.Builder()
                .setCapacity(20)
                .build();

        ShuttleOperator operator = new ShuttleOperator.Builder()
                .setFirstName("Tom")
                .setLastName("Driver")
                .setEmail(System.currentTimeMillis() + "@cput.ac.za")
                .setPassword("pass123")
                .setLicenseNumber("LIC54321")
                .setAssignedShuttle(shuttle)
                .build();

        Schedule schedule = new Schedule.Builder()
                .setShuttle(shuttle)
                .setOperator(operator)
                .setOrigin("District 6 Campus")
                .setDestination("Bellville Campus")
                .setDepartureTime(LocalDateTime.now().plusHours(1))
                .setArrivalTime(LocalDateTime.now().plusHours(3))
                .setAvailableSeats(20)
                .build();

        Schedule saved = scheduleService.create(schedule);
        scheduleId = saved.getScheduleId();

        System.out.println("Created Schedule: " + saved);
        Assertions.assertNotNull(saved);
    }

    @Test
    @Order(2)
    void readSchedule() {
        Schedule schedule = scheduleService.read(scheduleId);
        System.out.println("Read Schedule: " + schedule);
        Assertions.assertNotNull(schedule);
    }

    @Test
    @Order(3)
    void updateSchedule() {
        Schedule schedule = scheduleService.read(scheduleId);
        Schedule updated = new Schedule.Builder()
                .copy(schedule)
                .setDestination("Paarl")
                .build();
        Schedule saved = scheduleService.update(updated);
        System.out.println("Updated Schedule: " + saved);
        Assertions.assertEquals("Paarl", saved.getDestination());
    }

    @Test
    @Order(4)
    void getAllSchedules() {
        List<Schedule> schedules = scheduleService.getAll();
        System.out.println("All Schedules: ");
        schedules.forEach(System.out::println);
        Assertions.assertFalse(schedules.isEmpty());
    }

    // Optional: delete test (comment out if you want DB to keep data)
    @Test
    @Order(5)
    void deleteSchedule() {
        boolean deleted = scheduleService.delete(2L);
        System.out.println("Deleted Schedule: " + deleted);
        Assertions.assertTrue(deleted);
    }
}
