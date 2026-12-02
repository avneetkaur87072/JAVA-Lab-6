
import java.io.*;

class Experiment1 {
    public static void main(String[] args) {

        try {
            // Create a sample file
            FileOutputStream f = new FileOutputStream("input.txt");
            f.write("This is a sample file.".getBytes());
            f.close();

            // Copy file using byte streams
            FileInputStream fin = new FileInputStream("input.txt");
            FileOutputStream fout = new FileOutputStream("copy.txt");

            int ch;
            while ((ch = fin.read()) != -1) {
                fout.write(ch);
            }

            fin.close();
            fout.close();

            System.out.println("File copied successfully!");

            // Write student details using FileWriter
            FileWriter fw = new FileWriter("student.txt");

            fw.write("Name: Avneet\n");
            fw.write("Roll No: 101\n");
            fw.write("Course: Computer Engineering\n");

            fw.close();

            // Read student details using FileReader
            FileReader fr = new FileReader("student.txt");

            System.out.println("\nStudent Details:");

            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }

            fr.close();

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
