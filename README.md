## Roman-numeral-to-arabics-converter

This is my attempt on building a Java Main class roman numeral to arabics converter without any help from prompting AI.  

## Usage
1. clone this repo
2. start the converter with
```
$ javac Main.java
$ java Main
```
If you make any changes to the code, use ```./compile-run.sh``` script to rerun, otherwise you can rerun with ```./run.sh```.

## Potential issues
I am not completely sure if the ```invalidSequences``` array in ```checkInvalidSequence()``` method has all the possible invalid sequences in a roman numeral, 
or if it includes some sequences that are actually valid in some cases. Anyway, the point was to implement the validation logic manually and not use e.g. regexp.
