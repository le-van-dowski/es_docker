package it.priori;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class MyThread extends Thread {
    Socket s;
    static int id = 0;

    public MyThread(Socket socket) {
        s = socket;
    }

    public void run() {

        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            DataOutputStream outBinary = new DataOutputStream(s.getOutputStream());

            String first_line = in.readLine(); 
            System.out.println(first_line);
            String header;
            do {
                header = in.readLine();
                System.out.println(header);
            } while (!header.isEmpty());

            // parts = [0] -> metodo, [1] -> path, [2] -> versione
            String[] parts = first_line.split(" ");
            File file = new File("htdocs" + parts[1]);

            String server_name = "APserver";

            if (!parts[0].equals("GET")) {
                out.println(parts[2] + "405 METHOD NOT ALLOWED");
                out.println("Server:" + server_name);
                out.println("");
            } else {
                char lastChar = parts[1].charAt((parts[1].length() - 1));

                if (lastChar == '/') {
                    file = new File("htdocs" + parts[1] + "index.html");
                }
                
                if (file.isDirectory()) {

                    out.println(parts[2] + " 301 MOVED PERMANENTLY");
                    out.println("Location: " + parts[1] + "/");
                    out.println("Server:" + server_name);
                    out.println("");

                } else if (file.exists()) {

                    // header
                    out.println(parts[2] + "200 OK");
                    out.println("Content-Length: " + file.length());
                    out.println("Content-Type: " + getContentType(file));
                    out.println("Server:" + server_name);
                    out.println("");

                    // body - contenuto file
                    InputStream input = new FileInputStream(file);
                    byte[] buf = new byte[8193];
                    int n;
                    while ((n = input.read(buf)) != -1) {
                        outBinary.write(buf, 0, n);
                    }
                    input.close();

                } else {

                    String content = "404 - PAGE NOT FOUND";
                    out.println(parts[2] + " 404 NOT FOUND");
                    out.println("Content-Length: " + file.length());
                    out.println("Content-Type: " + getContentType(file));
                    out.println("Server:" + server_name);
                    out.println("");
                    out.println(content);

                }
            }

            s.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private static String getContentType(File f) {
        String name = f.getName();
        if (name.endsWith(".html")) {
            return "text/html";
        } else if (name.endsWith(".css")) {
            return "text/css";
        } else if (name.endsWith(".jpg") || name.endsWith(".jpeg")) {
            return "image/jpeg";
        } else if (name.endsWith(".png")) {
            return "image/png";
        } else {
            return "application/octet-stream";
        }
    }
}
