package javax.microedition.io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * J2ME HttpConnection stub for Android porting.
 * Phase 2: Will delegate to java.net.HttpURLConnection.
 */
public interface HttpConnection extends Connection {

    String GET  = "GET";
    String POST = "POST";
    String HEAD = "HEAD";

    int HTTP_OK           = 200;
    int HTTP_CREATED      = 201;
    int HTTP_NO_CONTENT   = 204;
    int HTTP_MOVED_PERM   = 301;
    int HTTP_MOVED_TEMP   = 302;
    int HTTP_NOT_MODIFIED = 304;
    int HTTP_BAD_REQUEST  = 400;
    int HTTP_UNAUTHORIZED = 401;
    int HTTP_FORBIDDEN    = 403;
    int HTTP_NOT_FOUND    = 404;
    int HTTP_SERVER_ERROR = 500;

    void setRequestMethod(String method) throws IOException;

    void setRequestProperty(String key, String value) throws IOException;

    int getResponseCode() throws IOException;

    String getResponseMessage() throws IOException;

    String getHeaderField(String name) throws IOException;

    long getLength();

    String getType();

    String getEncoding();

    String getURL();

    InputStream openInputStream() throws IOException;

    DataInputStream openDataInputStream() throws IOException;

    OutputStream openOutputStream() throws IOException;

    DataOutputStream openDataOutputStream() throws IOException;
}
