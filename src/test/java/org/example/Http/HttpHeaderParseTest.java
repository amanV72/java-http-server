package org.example.Http;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class HttpHeaderParseTest {

    private HttpParser httpParser;

    private Method parseHeaderMethod;

    @BeforeAll
    public void beforeClass() throws NoSuchMethodException {
        httpParser = new HttpParser();
        Class<HttpParser> cls= HttpParser.class;
        parseHeaderMethod= cls.getDeclaredMethod("parseHeaders", InputStreamReader.class, HttpRequest.class);
        parseHeaderMethod.setAccessible(true);
    }

    @Test
    public void testSimpleSingleHeader() throws InvocationTargetException, IllegalAccessException {
        HttpRequest request= new HttpRequest();
        parseHeaderMethod.invoke(httpParser,generateSimpleSingleHeaderMessage(),request);

        assertEquals(1,request.getHeaderNames().size());
        assertEquals("localhost:8080",request.getHeaders("Host"));
    }

    @Test
    public void testSimpleMultipleHeader() throws InvocationTargetException, IllegalAccessException {
        HttpRequest request= new HttpRequest();
        parseHeaderMethod.invoke(httpParser,generateSimpleMultipleHeaderMessage(),request);

        assertEquals(11,request.getHeaderNames().size());
        assertEquals("localhost:8080",request.getHeaders("Host"));
    }



    private InputStreamReader generateSimpleSingleHeaderMessage() {
        String rawData = "Host: localhost:8080\r\n" ;
//                "Connection: keep-alive\r\n" +
//                "sec-ch-ua: \"Not;A=Brand\";v=\"99\", \"Brave\";v=\"139\", \"Chromium\";v=\"139\"\r\n" +
//                "sec-ch-ua-mobile: ?0\r\n" +
//                "sec-ch-ua-platform: \"Windows\"\r\n" +
//                "Upgrade-Insecure-Requests: 1\r\n" +
//                "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/139.0.0.0 Safari/537.36\r\n" +
//                "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8\r\n" +
//                "Sec-GPC: 1\r\n" +
//                "Accept-Language: en-US,en;q=0.8\r\n" +
//                "Sec-Fetch-Site: none\r\n" +
//                "Sec-Fetch-Mode: navigate\r\n" +
//                "Sec-Fetch-User: ?1\r\n" +
//                "Sec-Fetch-Dest: document\r\n" +
//                "Accept-Encoding: gzip, deflate, br, zstd\r\n" +
//                "\r\n";
        InputStream stream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );

        InputStreamReader reader= new InputStreamReader(stream,StandardCharsets.US_ASCII);
        return reader;
    }

    private InputStreamReader generateSimpleMultipleHeaderMessage() {
        String rawData = "Host: localhost:8080\r\n" +
                "Connection: keep-alive\r\n" +
                "Upgrade-Insecure-Requests: 1\r\n" +
                "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/139.0.0.0 Safari/537.36\r\n" +
                "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8\r\n" +
                "Sec-GPC: 1\r\n" +
                "Accept-Language: en-US,en;q=0.8\r\n" +
                "Sec-Fetch-Site: none\r\n" +
                "Sec-Fetch-Mode: navigate\r\n" +
                "Sec-Fetch-User: ?1\r\n" +
                "Accept-Encoding: gzip, deflate, br, zstd\r\n" +
                "\r\n\r\n";
        InputStream stream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );

        InputStreamReader reader= new InputStreamReader(stream,StandardCharsets.US_ASCII);
        return reader;
    }

}
