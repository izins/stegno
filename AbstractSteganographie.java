
import java.awt.image.BufferedImage;

public abstract class AbstractSteganographie {

    protected String signature;
    protected int headerSize;
    protected SteganographieValidator validator;

    // Constructeur
    public AbstractSteganographie(String signature, int headerSize,
                                  SteganographieValidator validator) {
        this.signature = signature;
        this.headerSize = headerSize;
        this.validator = validator;
    }

    // Lire un canal : 0 = rouge, 1 = vert, 2 = bleu, 3 = alpha
    protected int readChannel(BufferedImage image, int x, int y, int channel) {

        int pixel = image.getRGB(x, y);

        switch (channel) {
            case 0:
                return (pixel >>> 16) & 0xFF; // Rouge
            case 1:
                return (pixel >>> 8) & 0xFF;  // Vert
            case 2:
                return pixel & 0xFF;          // Bleu
            case 3:
                return (pixel >>> 24) & 0xFF; // Alpha
            default:
                throw new IllegalArgumentException("Canal invalide");
        }
    }

    // Écrire dans un canal
    protected void writeChannel(BufferedImage image, int x, int y,
                                int channel, int value) {

        int pixel = image.getRGB(x, y);

        switch (channel) {
            case 0:
                pixel = (pixel & 0xFF00FFFF) | ((value & 0xFF) << 16);
                break;
            case 1:
                pixel = (pixel & 0xFFFF00FF) | ((value & 0xFF) << 8);
                break;
            case 2:
                pixel = (pixel & 0xFFFFFF00) | (value & 0xFF);
                break;
            case 3:
                pixel = (pixel & 0x00FFFFFF) | ((value & 0xFF) << 24);
                break;
            default:
                throw new IllegalArgumentException("Canal invalide");
        }

        image.setRGB(x, y, pixel);
    }

    // Lire un octet dans un seul pixel (RGBA)
    protected byte readByte(BufferedImage image, int pixelIndex) {

        int x = pixelIndex % image.getWidth();
        int y = pixelIndex / image.getWidth();

        int value = 0;

        for (int channel = 0; channel < 4; channel++) {

            int component = readChannel(image, x, y, channel);

            int bits = component & 0b11;

            value = (value << 2) | bits;
        }

        return (byte) value;
    }

    // Écrire un octet dans un seul pixel (RGBA)
    protected void writeByte(BufferedImage image, int pixelIndex, byte value) {

        int x = pixelIndex % image.getWidth();
        int y = pixelIndex / image.getWidth();

        int b = value & 0xFF;

        for (int channel = 0; channel < 4; channel++) {

            int shift = 6 - (channel * 2);

            int bits = (b >>> shift) & 0b11;

            int component = readChannel(image, x, y, channel);

            int newComponent = (component & 0xFC) | bits;

            writeChannel(image, x, y, channel, newComponent);
        }
    }
}

