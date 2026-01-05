import java.io.*;
import java.util.*;

public class FileSplitterQueue {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nama file teks: ");
        String fileName = scanner.nextLine();

        System.out.print("Masukkan jumlah baris per potongan: ");
        int linesPerPart = scanner.nextInt();

        Queue<String> queue = new LinkedList<>();

        // Membaca file dan memasukkan ke Queue
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                queue.add(line);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file!");
            return;
        }

        int part = 1;

        // Memotong file menggunakan Queue
        while (!queue.isEmpty()) {
            try (BufferedWriter bw = new BufferedWriter(
                    new FileWriter("output_part_" + part + ".txt"))) {

                for (int i = 0; i < linesPerPart && !queue.isEmpty(); i++) {
                    bw.write(queue.poll());
                    bw.newLine();
                }

                System.out.println("output_part_" + part + ".txt berhasil dibuat");
                part++;

            } catch (IOException e) {
                System.out.println("Gagal menulis file!");
            }
        }

        scanner.close();
    }
}
