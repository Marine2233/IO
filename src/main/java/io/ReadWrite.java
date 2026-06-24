package io;

import java.io.*;

public class ReadWrite {
    public static void main(String[] args) {

        int count = 0;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt",true));
             BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            for (int i = 0; i < 10; i++) {
                writer.write("Student- " + i);
                writer.newLine();
            }
            writer.flush();
            writeNewStudent(writer ,"Michael Phelps");

            String line ;
            //= reader.readLine();
            while ((line = reader.readLine()) != null) {
                count++;
                System.out.println(line);
            }
            System.out.println("Строк в файле: "+count);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void writeNewStudent(BufferedWriter writer,String name) throws IOException {
        writer.write("Новый ученик: " + name);
        writer.newLine();
        writer.flush();
    }
}