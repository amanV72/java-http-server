package org.example.core;

import org.example.Http.HttpPArsingException;
import org.example.Http.HttpParser;
import org.example.Http.HttpRequest;
import org.example.core.io.ReadFileException;
import org.example.core.io.WebRootHandler;
import org.example.core.io.WebRootNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class HttpConnectionWorkerThread extends Thread {
    private final static Logger LOGGER = LoggerFactory.getLogger(HttpConnectionWorkerThread.class);


    private Socket socket;
    private HttpParser parser;
    private HttpRequest httpRequest;

    public HttpConnectionWorkerThread(Socket socket) {
        this.socket = socket;
        parser = new HttpParser();
        httpRequest = new HttpRequest();
    }

    @Override
    public void run() {
        InputStream inputStream = null;
        OutputStream outputStream = null;
        try {
            inputStream = socket.getInputStream();
            outputStream = socket.getOutputStream();


            httpRequest = parser.parseHttpReq(inputStream);

            String reqTarget = httpRequest.getRequestTarget();
            //  System.out.println("/////////////////"+reqTarget);
            String httpVersion = httpRequest.getOriginalHttpVersion();
            // System.out.println("/////////////////"+httpVersion);

            WebRootHandler webRootHandler = new WebRootHandler("webroot");
            try {
                byte[] fileBytes = webRootHandler.getFileByteArrayData(reqTarget);
                String mimeType = webRootHandler.getFileMimeType(reqTarget);
                String response =
                        httpVersion + " 200 OK\r\n" +
                                "Content-Type: " + mimeType + "\r\n" +
                                "Content-Length: " + fileBytes.length + "\r\n" +
                                "\r\n";
                outputStream.write(response.getBytes());
                outputStream.write(fileBytes);
            } catch (FileNotFoundException e) {
                String response =
                        "HTTP/1.1 404 Not Found\r\n" +
                                "Content-Type: text/plain\r\n" +
                                "Content-Length: 13\r\n" +
                                "\r\n" +
                                "404 Not Found";
                outputStream.write(response.getBytes());
            } catch (ReadFileException e) {
                throw new RuntimeException(e);
            }


            LOGGER.info("Connection Processing Finished.");
        } catch (IOException e) {
            LOGGER.error("Problem with Communication{}", String.valueOf(e));
            e.printStackTrace();
            //TODO handle later
        } catch (HttpPArsingException | WebRootNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e) {
                }
            }
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException e) {
                }
            }

        }
    }
}
