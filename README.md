# cs4j-examples
A series of files demonstrating various use cases of the [CS4J library](https://github.com/SciCompJ/cs4j).

## Basic Example

The [BasicExample.java](src/main/java/net/sci/demos/array/BasicExample.java) file demonstrates basic usage of the Array interface. Sample output:

```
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
```
