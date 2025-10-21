package za.ca.cput.controller;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import za.ca.cput.domain.QRCode;
import za.ca.cput.service.qRCodeService.QRCodeService;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class QRCodeControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private QRCodeService qrCodeService;

    private final String BASE_URL = "http://localhost:8080/busBuddy/qrcode";

    private static QRCode testQRCode;

    @BeforeEach
    void setup() {
        QRCode qrCode = new QRCode.Builder()
                .setData("https://example.com")
                .setFormat("QR_CODE")
                .setImage(new byte[]{1, 2, 3, 4})
                .build();
        testQRCode = qrCodeService.create(qrCode);
    }

    @Test
    @Order(1)
    void createQRCode() {
        QRCode newQRCode = new QRCode.Builder()
                .setData("https://test.com")
                .setFormat("QR_CODE")
                .setImage(new byte[]{5, 6, 7, 8})
                .build();

        ResponseEntity<QRCode> response = restTemplate.postForEntity(BASE_URL + "/create", newQRCode, QRCode.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());

        QRCode created = response.getBody();
        assertNotNull(created);
        assertEquals("https://test.com", created.getData());
        System.out.println("✅ Created QRCode: " + created);
        testQRCode = created;
    }

    @Test
    @Order(2)
    void readQRCode() {
        ResponseEntity<QRCode> response = restTemplate.getForEntity(BASE_URL + "/read/" + testQRCode.getId(), QRCode.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());

        System.out.println("✅ Read QRCode: " + response.getBody());
    }

    @Test
    @Order(3)
    void updateQRCode() {
        QRCode updatedQRCode = new QRCode.Builder()
                .setId(testQRCode.getId())
                .setData("https://updated.com")
                .setFormat(testQRCode.getFormat())
                .setImage(testQRCode.getImage())
                .build();

        ResponseEntity<QRCode> response = restTemplate.postForEntity(BASE_URL + "/update", updatedQRCode, QRCode.class);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("https://updated.com", response.getBody().getData());

        System.out.println("✅ Updated QRCode: " + response.getBody());
        testQRCode = response.getBody();
    }

    @Test
    @Order(4)
    void deleteQRCode() {
        ResponseEntity<Void> response = restTemplate.exchange(BASE_URL + "/delete/" + testQRCode.getId(),
                HttpMethod.DELETE, null, Void.class);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        System.out.println("✅ Deleted QRCode with ID: " + testQRCode.getId());
    }
}
