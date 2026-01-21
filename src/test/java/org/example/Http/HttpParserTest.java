package org.example.Http;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class HttpParserTest {

    private HttpParser httpParser;

    @BeforeAll
    public void beforeClass() {
        httpParser = new HttpParser();
    }

    @Test
    void parseHttpReq() {
        HttpRequest request = null;
        try {
            request = httpParser.parseHttpReq(generateValidGetTestCase());
        } catch (HttpPArsingException e) {
            fail();
        }
        assertNotNull(request);
        assertEquals(request.getMethod(), HttpMethod.GET);
        assertEquals(request.getRequestTarget(),"/");
    }

    @Test
    void parseHttpReqBadMethod1() {
        try {
            HttpRequest request = httpParser.parseHttpReq(generateBadTestCaseMethodName1());
            fail();
        } catch (HttpPArsingException e) {
            assertEquals(e.getErrorCode(), HttpStatusCode.SERVER_ERROR_501_NOT_IMPLEMENTED);
        }


    }

    @Test
    void parseHttpReqBadMethod2() {
        try {
            HttpRequest request = httpParser.parseHttpReq(generateBadTestCaseMethodName2());
            fail();
        } catch (HttpPArsingException e) {
            assertEquals(e.getErrorCode(), HttpStatusCode.SERVER_ERROR_501_NOT_IMPLEMENTED);
        }


    }

    @Test
    void parseHttpReqInvalidNoOfItems3() {
        try {
            HttpRequest request = httpParser.parseHttpReq(generateBadTestCaseRequestLineInvNumItem3());
            fail();
        } catch (HttpPArsingException e) {
            assertEquals(e.getErrorCode(), HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST);
        }


    }
    @Test
    void parseHttpReqEmptyReqLine() {
        try {
            HttpRequest request = httpParser.parseHttpReq(generateBadTestCaseEmptyReqLine());
            fail();
        } catch (HttpPArsingException e) {
            assertEquals(e.getErrorCode(), HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST);
        }


    }
    @Test
    void parseHttpReqOnlyCRnoLF() {
        try {
            HttpRequest request = httpParser.parseHttpReq(
                    generateBadTestCaseOnlyCRnoLF()
            );
            fail();
        } catch (HttpPArsingException e) {
            assertEquals(e.getErrorCode(), HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST);
        }


    }
    @Test
    void parseHttpReqBadHttpVersion() {
        try {
            HttpRequest request = httpParser.parseHttpReq(
                    generateBadHttpVersionTestCase()
            );
            fail();
        } catch (HttpPArsingException e) {
            assertEquals(e.getErrorCode(), HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST);
        }


    }

    private InputStream generateValidGetTestCase() {
        String rawData = "GET / HTTP/1.1\r\n" +
                "Host: localhost:8080\r\n" +
                "Connection: keep-alive\r\n" +
                "sec-ch-ua: \"Not;A=Brand\";v=\"99\", \"Brave\";v=\"139\", \"Chromium\";v=\"139\"\r\n" +
                "sec-ch-ua-mobile: ?0\r\n" +
                "sec-ch-ua-platform: \"Windows\"\r\n" +
                "Upgrade-Insecure-Requests: 1\r\n" +
                "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/139.0.0.0 Safari/537.36\r\n" +
                "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8\r\n" +
                "Sec-GPC: 1\r\n" +
                "Accept-Language: en-US,en;q=0.8\r\n" +
                "Sec-Fetch-Site: none\r\n" +
                "Sec-Fetch-Mode: navigate\r\n" +
                "Sec-Fetch-User: ?1\r\n" +
                "Sec-Fetch-Dest: document\r\n" +
                "Accept-Encoding: gzip, deflate, br, zstd\r\n" +
                "\r\n";
        InputStream stream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );
        return stream;
    }


    private InputStream generateBadTestCaseMethodName1() {
        String rawData = "GeT / HTTP/1.1\r\n" +
                "Host: localhost:8080\r\n" +
                "Accept-Language: en-US,en;q=0.8\r\n" +
                "\r\n";
        InputStream stream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );
        return stream;
    }

    private InputStream generateBadTestCaseMethodName2() {
        String rawData = "GETTT / HTTP/1.1\r\n" +
                "Host: localhost:8080\r\n" +
                "Accept-Language: en-US,en;q=0.8\r\n" +
                "\r\n";
        InputStream stream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );
        return stream;
    }

    private InputStream generateBadTestCaseRequestLineInvNumItem3() {
        String rawData = "GET / AAAAA HTTP/1.1\r\n" +
                "Host: localhost:8080\r\n" +
                "Accept-Language: en-US,en;q=0.8\r\n" +
                "\r\n";
        InputStream stream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );
        return stream;
    }

    private InputStream generateBadTestCaseEmptyReqLine() {
        String rawData = "\r\n" +
                "Host: localhost:8080\r\n" +
                "Accept-Language: en-US,en;q=0.8\r\n" +
                "\r\n";
        InputStream stream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );
        return stream;
    }

    private InputStream generateBadTestCaseOnlyCRnoLF() {
        String rawData = "GET / HTTP/1.1\r" +
                "Host: localhost:8080\r\n" +
                "Accept-Language: en-US,en;q=0.8\r\n" +
                "\r\n";
        InputStream stream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );
        return stream;
    }

    private InputStream generateBadHttpVersionTestCase() {
        String rawData = "GET / HTP/1.1\r" +
                "Host: localhost:8080\r\n" +
                "Accept-Language: en-US,en;q=0.8\r\n" +
                "\r\n";
        InputStream stream = new ByteArrayInputStream(
                rawData.getBytes(
                        StandardCharsets.US_ASCII
                )
        );
        return stream;
    }


}