package org.example.Http;

import org.example.config.HttpConfigurationException;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HttpRequest extends HttpMessage{
    private HttpMethod method;;
    private String requestTarget;
    private String originalHttpVersion; //literal from the request
    private HttpVersion bestCompatibleVersion;
    private Map<String,String> headers=new HashMap<>();


    public HttpRequest() {
    }

    public HttpMethod getMethod() {
        return method;
    }

    public void setMethod(String methodName) throws HttpPArsingException {
        for(HttpMethod method:HttpMethod.values()){
            if(methodName.equals(method.name())){
                this.method=method;
                return;
            }
        }
        throw new HttpPArsingException(HttpStatusCode.SERVER_ERROR_501_NOT_IMPLEMENTED);
    }

    public String getRequestTarget() {
        return requestTarget;
    }

    public void setRequestTarget(String requestTarget) throws HttpPArsingException {
        if(requestTarget == null || requestTarget.length()==0){
            throw new HttpPArsingException(HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST);
        }
        this.requestTarget = requestTarget;
    }

    public String getOriginalHttpVersion() {
        return originalHttpVersion;
    }

    public void setOriginalHttpVersion(String originalHttpVersion) throws BadHttpVersionException, HttpPArsingException {
        this.originalHttpVersion = originalHttpVersion;
        this.bestCompatibleVersion=HttpVersion.getBestCompatibleVersion(originalHttpVersion);
        if(this.bestCompatibleVersion==null){
            throw new HttpPArsingException(HttpStatusCode.SERVER_ERROR_505_HTTP_VERSION_NOT_SUPPORTED);

        }
    }

    public void addHeaders(String headerName,String headerValue) {
        headers.put(headerName,headerValue);
    }

    public Set<String> getHeaderNames() {
        return headers.keySet();
    }
    public String getHeaders(String headerName){
        return headers.get(headerName);

    }
}
