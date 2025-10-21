package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.Schedule;
import za.ca.cput.domain.Shuttle;
import za.ca.cput.domain.ShuttleOperator;
import za.ca.cput.service.scheduleService.ScheduleService;
import za.ca.cput.service.shuttleService.ShuttleService;
import za.ca.cput.service.shuttleOperatorService.ShuttleOperatorService;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ScheduleControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ScheduleService scheduleService;

    @Autowired
    private ShuttleService shuttleService;

    @Autowired
    private ShuttleOperatorService operatorService;

    private final String BASE_URL = "http://localhost:8080/busBuddy/schedule";

    private Schedule testSchedule;
    private Shuttle shuttle;
    private ShuttleOperator operator;

    @BeforeEach
    void setup() {
        // 1️⃣ Persist shuttle if not already persisted
        ShuttleOperator operator = new ShuttleOperator.Builder()
                .setFirstName("Sam")
                .setLastName("Driver")
                .setEmail(System.currentTimeMillis() + "@cput.ac.za")
                .setPassword("pass123")
                .setLicenseNumber("LIC12345")
                .build();
        operator = operatorService.create(operator);  // adjust if your entity uses auto-gen IDs or relationships

        shuttle = new Shuttle.Builder()
                .setCapacity(15)
                .setLicensePlate("CA12345")
                .setOperator(operator)
                .build();
        shuttle = shuttleService.create(shuttle);

        // 3️⃣ Fetch the persisted shuttle & operator to ensure they're managed
        Shuttle managedShuttle = shuttleService.read(shuttle.getShuttleId());
        ShuttleOperator managedOperator = operatorService.read(operator.getOperatorId());

        // 4️⃣ Create and persist schedule with managed entities
        Schedule scheduleToPersist = new Schedule.Builder()
                .setShuttle(managedShuttle)
                .setOperator(managedOperator)
                .setOrigin("District 6 Campus")
                .setDestination("Bellville Campus")
                .setDepartureTime(LocalDateTime.now().plusHours(1))
                .setArrivalTime(LocalDateTime.now().plusHours(2))
                .setAvailableSeats(15)
                .build();

        testSchedule = scheduleService.create(scheduleToPersist);

        System.out.println("✅ Setup complete: Schedule ID " + testSchedule.getScheduleId());
    }


    @Test
    @Order(1)
    void createSchedule() {
        Schedule newSchedule = new Schedule.Builder()
                .setShuttle(shuttle)
                .setOperator(operator)
                .setOrigin("District 6 Campus")
                .setDestination("Bellville Campus")
                .setDepartureTime(LocalDateTime.now().plusHours(3))
                .setArrivalTime(LocalDateTime.now().plusHours(4))
                .setAvailableSeats(10)
                .build();

        ResponseEntity<Schedule> response = restTemplate.postForEntity(BASE_URL + "/create", newSchedule, Schedule.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());

        Schedule created = response.getBody();
        assertNotNull(created);
        System.out.println("✅ Created Schedule: " + created);

        testSchedule = created;
    }

    @Test
    @Order(2)
    void readSchedule() {
        ResponseEntity<Schedule> response = restTemplate.getForEntity(BASE_URL + "/read/" + 1L, Schedule.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

        System.out.println("✅ Read Schedule: " + response.getBody());
    }

    @Test
    @Order(3)
    void updateSchedule() {
        Schedule updatedSchedule = new Schedule.Builder()
                .copy(testSchedule)
                .setDestination("Mowbray Campus")
                .build();

        ResponseEntity<Schedule> response = restTemplate.exchange(BASE_URL + "/update",
                HttpMethod.POST,
                new HttpEntity<>(updatedSchedule),
                Schedule.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());

        System.out.println("✅ Updated Schedule: " + response.getBody());
        testSchedule = response.getBody();
    }

    @Test
    @Order(4)
    void getAllSchedules() {
        ResponseEntity<Schedule[]> response = restTemplate.getForEntity(BASE_URL + "/getAll", Schedule[].class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length > 0);

        System.out.println("✅ All Schedules: ");
        for (Schedule s : response.getBody()) {
            System.out.println(s);
        }
    }

    @Test
    @Order(5)
    void deleteSchedule() {
        ResponseEntity<Void> response = restTemplate.exchange(BASE_URL + "/delete/" + 1L,
                HttpMethod.DELETE,
                null,
                Void.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        System.out.println("✅ Deleted Schedule with ID: " + testSchedule.getScheduleId());
    }
}
