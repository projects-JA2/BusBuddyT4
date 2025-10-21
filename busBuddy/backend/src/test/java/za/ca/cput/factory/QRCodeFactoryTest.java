package za.ca.cput.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.domain.QRCode;

import static org.junit.jupiter.api.Assertions.*;

class QRCodeFactoryTest {

    @Test
    void createQRCode() {
        // Sample data
        String data = "https://example.com";
        String format = "PNG";
        byte[] sampleImage = {0x01, 0x02, 0x03, 0x04};

        // Create QRCode using factory
        QRCode qrCode = QRCodeFactory.createQRCode(data, format, sampleImage);

        // Assertions
        assertNotNull(qrCode);
        assertEquals(data, qrCode.getData());
        assertEquals(format, qrCode.getFormat());
        assertEquals(sampleImage, qrCode.getImage());
    }
}
