package za.ca.cput.service.qRCodeService;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ca.cput.domain.QRCode;

import java.util.Arrays;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class QRCodeServiceTest {

    @Autowired
    private QRCodeService qrCodeService;

    private static QRCode qrCode;

    @BeforeAll
    static void setup() {
        // Example QR code image as byte array
        byte[] sampleImage = {0x01, 0x02, 0x03, 0x04};
        qrCode = new QRCode.Builder()
                .setData("https://example.com")
                .setFormat("PNG")
                .setImage(sampleImage)
                .build();
    }

    @Test
    @Order(1)
    void createQRCode_success() {
        QRCode savedQRCode = qrCodeService.create(qrCode);
        assertNotNull(savedQRCode.getId());

        System.out.println("Created QRCode:");
        System.out.println("ID: " + savedQRCode.getId());
        System.out.println("Data: " + savedQRCode.getData());
        System.out.println("Format: " + savedQRCode.getFormat());
        System.out.println("Image (Base64): " + Base64.getEncoder().encodeToString(savedQRCode.getImage()));

        qrCode = savedQRCode;
    }

    @Test
    @Order(2)
    void readQRCode_success() {
        QRCode found = qrCodeService.read(qrCode.getId());
        assertNotNull(found);

        System.out.println("Read QRCode:");
        System.out.println("ID: " + found.getId());
        System.out.println("Data: " + found.getData());
        System.out.println("Format: " + found.getFormat());
        System.out.println("Image (Base64): " + Base64.getEncoder().encodeToString(found.getImage()));
    }

    @Test
    @Order(3)
    void updateQRCode_success() {
        byte[] updatedImage = {0x0A, 0x0B, 0x0C};
        QRCode updatedQRCode = new QRCode.Builder()
                .setId(qrCode.getId())
                .setData("https://updated.com")
                .setFormat("JPEG")
                .setImage(updatedImage)
                .build();

        QRCode saved = qrCodeService.update(updatedQRCode);
        assertNotNull(saved);

        System.out.println("Updated QRCode:");
        System.out.println("ID: " + saved.getId());
        System.out.println("Data: " + saved.getData());
        System.out.println("Format: " + saved.getFormat());
        System.out.println("Image (Base64): " + Base64.getEncoder().encodeToString(saved.getImage()));

        qrCode = saved;
    }

    @Test
    @Order(4)
    void deleteQRCode_success() {
        boolean deleted = qrCodeService.delete(qrCode.getId());
        assertTrue(deleted);
        assertNull(qrCodeService.read(qrCode.getId()));

        System.out.println("Deleted QRCode with ID: " + qrCode.getId());
    }
}
