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

    /**
     * This test creates an image with an Off White background and a turquoise grid.
     * The image size is 800x500 pixels.
     * The grid has 16 columns and 10 rows (50x50 pixel cells).
     * The result is saved to images/grid_test.png.
     */
    @Test
    void testWriteImage()
    {
        final int width = 800;
        final int height = 500;
        final int columns = 16;
        final int rows = 10;

        // Calculate cell size
        final int cellWidth = width / columns;
        final int cellHeight = height / rows;

        ImageWriter imageWriter = new ImageWriter(width, height);
        Color backgroundColor = new Color(249, 247, 232);
        Color gridColor = new Color(98, 191, 173);

        // Fill all pixels with background color
        for (int y = 0; y < imageWriter.nY(); y++)
        {
            for (int x = 0; x < imageWriter.nX(); x++)
            {
                imageWriter.writePixel(x, y, backgroundColor);
            }
        }

        for (int y = 0; y < height; y++)
        {
            for (int x = 0; x < width; x++)
            {
                //imageWriter.writePixel(x, y, backgroundColor); // Fill background
                if (x % cellWidth == 0 || y % cellHeight == 0 || x == width -1 || y == height -1)
                {
                    imageWriter.writePixel(x, y, gridColor);
                }
            }
        }


        imageWriter.writeToImage("testImage");
    }



}
