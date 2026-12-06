// Advent of Code 2026
// https://adventofcode.com/2026

// Imports for file processing and arrays
import java.nio.file.*;
import java.util.*;

class Main {

  public static void main(String[] args) throws java.io.IOException {

    List<String> lines = Files.readAllLines(Paths.get("data","03_data.txt"));
    Day03.Run(lines); 
  }

}