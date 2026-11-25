/**
 * 
 */
package nets.sci.demos.array;

import java.util.Arrays;

import net.sci.array.Array;
import net.sci.array.Array2D;
import net.sci.array.numeric.Float32;
import net.sci.array.numeric.Float32Array2D;

/**
 * A basic example of using {@code Array} classes.
 * 
 * <p>
 * To run the example using eclipse, right-click on the file and choose
 * "Run As -> Java Application"
 * 
 * <p>
 * Should print the following:
 * {@snippet lang="none":
Basic example to use the CS4J library
array shape: [5, 4]
array dimensions: 2
array element class: class net.sci.array.numeric.Float32
array.toString(): (5 x 4) Float32 array
array.printContent(): 
 11.0000 12.0000 13.0000 14.0000 15.0000
 21.0000 22.0000 23.0000 24.0000 25.0000
 31.0000 32.0000 33.0000 34.0000 35.0000
 41.0000 42.0000 43.0000 44.0000 45.0000
reshaped array: 
 11.0000 12.0000 13.0000 14.0000
 15.0000 21.0000 22.0000 23.0000
 24.0000 25.0000 31.0000 32.0000
 33.0000 34.0000 35.0000 41.0000
 42.0000 43.0000 44.0000 45.0000
array.get(2,1): Float32(23,000000)
sum of element values: 560.0
}
 */
public class BasicExample
{
    /**
     * The main method.
     * @param args not necessary
     */
    public static void main(String[] args)
    {
        System.out.println("Basic example to use the CS4J library");

        // Create a new Array:
        Array<Float32> array = Float32Array2D.of(new float[][] { 
            { 11, 12, 13, 14, 15 }, { 21, 22, 23, 24, 25 }, 
            { 31, 32, 33, 34, 35 }, { 41, 42, 43, 44, 45 } });

        // Basic queries
        System.out.println("array shape: " + Arrays.toString(array.size()));
        System.out.println("array dimensions: " + array.dimensionality());
        System.out.println("array element class: " + array.elementClass());
        System.out.println("array.toString(): " + array.toString());
        System.out.println("array.printContent(): ");
        ((Array2D<?>) array).printContent();
        
        // reshape an array
        Array<Float32> reshaped = array.reshape(4, 5);
        System.out.println("reshaped array: ");
        Array2D.wrap(reshaped).printContent();
        
        // access element at a given position
        System.out.println("array.get(2,1): " + array.get(new int[] {2, 1}));
        
        // iterate over elements of an array
        // (computing the sum requires element to implement the "Scalar" interface)
        double sum = 0.0;
        for (Float32 element : array)
        {
            sum += element.value();
        }
        System.out.println("sum of element values: " + sum);
    }

}
