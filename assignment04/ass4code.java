package mpjass4;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// runnable class for file upload
class FileUploadThread extends Thread {

    private String fileName;
    private String filePath;

    public FileUploadThread(String fileName, String filePath) {
        this.fileName = fileName;
        this.filePath = filePath;
    }

    @Override
    public void run() {
        System.out.println("[" + fileName + "] Upload started by thread: " + Thread.currentThread().getName());

        try {
            File file = new File(filePath);

            if (!file.exists()) {
                throw new FileNotFoundException("File not found: " + filePath);
            }

            if (!file.canRead()) {
                throw new IOException("File cannot be read (access denied): " + filePath);
            }

            FileInputStream fis = new FileInputStream(file);
            byte[] buffer = new byte[1024];
            int bytesRead;
            long totalBytes = 0;

            System.out.println("[" + fileName + "] File size: " + file.length() + " bytes");

            while ((bytesRead = fis.read(buffer)) != -1) {
                totalBytes += bytesRead;

                // simulate network upload delay
                Thread.sleep(100);

                System.out.println("[" + fileName + "] Uploaded " + totalBytes + " / " + file.length() + " bytes...");
            }

            fis.close();
            System.out.println("[" + fileName + "] Upload COMPLETE. Total bytes: " + totalBytes);

        } catch (FileNotFoundException e) {
            System.out.println("[" + fileName + "] ERROR - " + e.getMessage());

        } catch (IOException e) {
            System.out.println("[" + fileName + "] FILE ACCESS ERROR - " + e.getMessage());

        } catch (InterruptedException e) {
            System.out.println("[" + fileName + "] UPLOAD INTERRUPTED - " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}

public class mpjass4 {

    public static void main(String[] args) {

        System.out.println("===== Cloud File Upload Manager =====");
        System.out.println("Starting parallel file uploads...\n");

        // Add your file names and their full paths here
        // file3.txt is missing intentionally to demonstrate FileNotFoundException
        String[][] files = {
            {"file1.txt", "/Users/taneeshabadhe/Desktop/college/MPJ/mpjass4/file1.txt"},
            {"file2.txt", "/Users/taneeshabadhe/Desktop/college/MPJ/mpjass4/file2.txt"},
            {"file3.txt", "/Users/taneeshabadhe/Desktop/college/MPJ/mpjass4/file3.txt"}
        };

        List<FileUploadThread> threads = new ArrayList<>();

        for (String[] file : files) {
            FileUploadThread t = new FileUploadThread(file[0], file[1]);
            threads.add(t);
        }

        // Start all threads in parallel
        for (FileUploadThread t : threads) {
            t.start();
        }

        // Wait for all threads to finish
        for (FileUploadThread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\n===== All upload tasks completed =====");
    }
}
