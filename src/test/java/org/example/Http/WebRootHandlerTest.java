package org.example.Http;

import org.example.core.io.ReadFileException;
import org.example.core.io.WebRootHandler;
import org.example.core.io.WebRootNotFoundException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class WebRootHandlerTest {

    WebRootHandler webRootHandler;

    private Method checkIfEndsWithSlash;

    private Method checkIfProvidedRelativePathExists;


    @BeforeAll
    public void beforeClass() throws NoSuchMethodException, WebRootNotFoundException {
        webRootHandler= new WebRootHandler("webroot");
        Class<WebRootHandler> cls= WebRootHandler.class;
        checkIfEndsWithSlash=cls.getDeclaredMethod("checkIfEndsWithSlash", String.class);
        checkIfEndsWithSlash.setAccessible(true);

        checkIfProvidedRelativePathExists=cls.getDeclaredMethod("checkIfProvidedRelativePathExists", String.class);
        checkIfProvidedRelativePathExists.setAccessible(true);
    }

    @Test
    void constructGoodPath(){
        try {
            WebRootHandler webRootHandler= new WebRootHandler("C:\\intellij\\projects\\java_http\\webroot");
        }catch (WebRootNotFoundException e){
            fail(e);
        }
    }

    @Test
    void constructBadPath(){
        try {
            WebRootHandler webRootHandler= new WebRootHandler("C:\\intellij\\projects\\java_http\\webroot2");
            fail();
        }catch (WebRootNotFoundException e){

        }
    }

    @Test
    void constructGoodPath2(){
        try {
            WebRootHandler webRootHandler= new WebRootHandler("webroot");
        }catch (WebRootNotFoundException e){
            fail(e);
        }
    }

    @Test
    void constructBadPath2(){
        try {
            WebRootHandler webRootHandler= new WebRootHandler("webroot2");
            fail();
        }catch (WebRootNotFoundException e){

        }
    }

    @Test
    void CheckIfEndsWithSlashFalse(){
        try {
            boolean result=(Boolean)checkIfEndsWithSlash.invoke(webRootHandler,"index.html");
            assertFalse(result);
        }catch (IllegalAccessException | InvocationTargetException e){
            fail(e);
        }
    }

    @Test
    void CheckIfEndsWithSlashFalse2(){
        try {
            boolean result=(Boolean)checkIfEndsWithSlash.invoke(webRootHandler,"/index.html");
            assertFalse(result);
        }catch (IllegalAccessException | InvocationTargetException e){
            fail(e);
        }
    }

    @Test
    void CheckIfEndsWithSlashFalse3(){
        try {
            boolean result=(Boolean)checkIfEndsWithSlash.invoke(webRootHandler,"/private/index.html");
            assertFalse(result);
        }catch (IllegalAccessException | InvocationTargetException e){
            fail(e);
        }
    }

    @Test
    void CheckIfEndsWithSlashTrue(){
        try {
            boolean result=(Boolean)checkIfEndsWithSlash.invoke(webRootHandler,"/");
            assertTrue(result);
        }catch (IllegalAccessException | InvocationTargetException e){
            fail(e);
        }
    }

    @Test
    void CheckIfEndsWithSlashTrue2(){
        try {
            boolean result=(Boolean)checkIfEndsWithSlash.invoke(webRootHandler,"/private/");
            assertTrue(result);
        }catch (IllegalAccessException | InvocationTargetException e){
            fail(e);
        }
    }

    @Test
    void CheckIfProvidedRelativePathExists(){
        try {
            boolean result=(Boolean)checkIfProvidedRelativePathExists.invoke(webRootHandler,"/index.html");
            assertTrue(result);
        }catch (IllegalAccessException | InvocationTargetException e){
            fail(e);
        }
    }

    @Test
    void CheckIfProvidedRelativePathExistsGoodRelativePath(){
        try {
            boolean result=(Boolean)checkIfProvidedRelativePathExists.invoke(webRootHandler,"/./././index.html");
            assertTrue(result);
        }catch (IllegalAccessException | InvocationTargetException e){
            fail(e);
        }
    }
    @Test
    void CheckIfProvidedRelativePathExistsDoesNotExist(){
        try {
            boolean result=(Boolean)checkIfProvidedRelativePathExists.invoke(webRootHandler,"/indexNotHere.html");
            assertFalse(result);
        }catch (IllegalAccessException | InvocationTargetException e){
            fail(e);
        }
    }


    @Test
    void CheckIfProvidedRelativePathExistsInvalid(){
        try {
            boolean result=(Boolean)checkIfProvidedRelativePathExists.invoke(webRootHandler,"/../LICENSE");
            assertFalse(result);
        }catch (IllegalAccessException | InvocationTargetException e){
            fail(e);
        }
    }

    @Test
    void testGetFileMimeTypeText(){
        try {
            String mimeType=webRootHandler.getFileMimeType("/");
            assertEquals("text/html",mimeType);

        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void testGetFileMimeTypeJPG(){
        try {
            String mimeType=webRootHandler.getFileMimeType("/testing.jpg");
            assertEquals("image/jpeg",mimeType);

        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void getFileByteArrayData(){
        try {
            assertTrue(webRootHandler.getFileByteArrayData("/").length>0);
        } catch (FileNotFoundException e) {
            fail(e);
        } catch (ReadFileException e) {
            fail(e);
        }
    }

    @Test
    void getFileByteArrayDataFIleNotThere(){
        try {
            webRootHandler.getFileByteArrayData("/test.html");
            fail();
        } catch (FileNotFoundException e) {

        } catch (ReadFileException e) {

        }
    }



}
