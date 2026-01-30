package utils;

import java.io.*;
import java.util.*;

public class FileUtils {

    public static List<String> readLines(String filepath) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filepath))) {
            String line;
            while((line = br.readLine()) != null){
                lines.add(line);
            }
        } catch (Exception e) {
            System.out.println("File read error: " + e.getMessage());
        }
        return lines;
    }
}
