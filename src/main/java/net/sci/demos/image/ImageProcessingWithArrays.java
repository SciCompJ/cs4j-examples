/**
 * 
 */
package net.sci.demos.image;

import java.io.File;
import java.io.IOException;

import net.sci.array.Array;
import net.sci.image.Image;
import net.sci.image.analyze.region2d.EquivalentEllipse2D;
import net.sci.image.binary.labeling.FloodFillComponentsLabeling2D;
import net.sci.image.connectivity.Connectivity2D;
import net.sci.image.filtering.BoxFilter;
import net.sci.image.morphology.filtering.WhiteTopHat;
import net.sci.image.morphology.strel.Strel2D;
import net.sci.image.segmentation.OtsuThreshold;
import net.sci.table.Table;
import net.sci.table.io.DelimitedTableWriter;

/**
 * 
 */
public class ImageProcessingWithArrays
{

    /**
     * @param args
     * @throws IOException 
     */
    public static void main(String[] args) throws IOException
    {
        System.out.println( "Start CS4J image processing demo." );

        System.out.println("Read input image");
        String fileName = ImageProcessingWithArrays.class.getResource("/images/grains.png").getFile();
        Image image = Image.readImage(new File(fileName));
            
        // get image data, by using direct class cast
        Array<?> array = image.getData();
            
        // retrieve image data size
        int sizeX = array.size(0);
        int sizeY = array.size(1);
        System.out.println("  image size: " + sizeX + "x" + sizeY);
            
        // apply top-hat filtering
        Strel2D strel = Strel2D.Shape.SQUARE.fromDiameter(31);
        WhiteTopHat topHat = new WhiteTopHat(strel);
        Array<?> arrayWTH = topHat.process(array);
            
        // median filtering
        BoxFilter filter = new BoxFilter(new int[] {3, 3});
        Array<?> filtered = filter.process(arrayWTH);
            
        // segment by using Otsu threshold
        Array<?> segmented = new OtsuThreshold().process(filtered);
           
        // compute connected component labeling
        Array<?> grainLabels = new FloodFillComponentsLabeling2D(Connectivity2D.C4).process(segmented);
          
        // create new image from parent image to keep spatial calibration
        Image grainLabelImage = new Image(grainLabels, image);
        
        // compute morphometry from calibrated label map
        Table resTable = new EquivalentEllipse2D().computeTable(grainLabelImage);
       
        // save results into a text file
        new DelimitedTableWriter().writeTable(resTable, new File("grain-ellipses.tsv"));
    }

}
