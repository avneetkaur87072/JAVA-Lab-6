
import java.io.*;

class Experiment2 {
    public static void main(String[] args) {

        int count = 0;

        try {
            // Create sample log file
            FileWriter fw = new FileWriter("log.txt");

            fw.write("Application started\n");
            fw.write("User logged in\n");
            fw.write("ERROR: File not found\n");
            fw.write("WARNING: Low memory\n");
            fw.write("Application closed\n");

            fw.close();

            // Read log file
            BufferedReader br = new BufferedReader(
                new FileReader("log.txt"));

            // Write filtered entries
            BufferedWriter bw = new BufferedWriter(
                new FileWriter("filtered.txt"));

            String line;

            while ((line = br.readLine()) != null) {
                count++;

                if (line.contains("ERROR") ||
                    line.contains("WARNING")) {

                    bw.write(line);
                    bw.newLine();
                }
            }

            br.close();
            bw.close();

            System.out.println("Total log entries: " + count);
            System.out.println("Filtered entries saved successfully!");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
