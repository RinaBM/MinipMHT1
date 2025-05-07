package renderer;

import org.junit.jupiter.api.Test;
import renderer.ImageWriter;
import primitives.Color;

/**
 * Unit tests for the {@link ImageWriter} class.
 * This test verifies the functionality of the ImageWriter class by creating an image with a grid pattern.
 * The test checks if the image is written correctly to a file.
 *
 * @author Rina Shira and Isca Sagron
 */
public class ImageWriterTest
{

    @Test
    void testWriteImage()
    {
        ImageWriter imageWriter = new ImageWriter(800, 500);
        Color gridColor = new Color(0, 0, 0);
        for (int i = 0; i < imageWriter.nX(); i++)
        {
            for (int j = 0; j < imageWriter.nY(); j++)
            {
                if (i % 50 == 0 || j % 50 == 0) { // קווים כל 50 פיקסלים
                    imageWriter.writePixel(i, j, gridColor);
                }
            }
        }
        imageWriter.writeToImage("testImage");
    }
}
