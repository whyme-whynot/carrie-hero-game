package javax.microedition.io;

import java.io.IOException;

/**
 * J2ME Connector stub for Android porting.
 * Phase 2: Will use java.net.HttpURLConnection to open HTTP connections.
 */
public class Connector {

    public static Connection open(String name) throws IOException {
        // Phase 2: parse URI scheme, create HttpURLConnection wrapper
        throw new IOException("Connector.open() not yet implemented for Android");
    }

    public static Connection open(String name, int mode) throws IOException {
        return open(name);
    }

    public static Connection open(String name, int mode, boolean timeouts) throws IOException {
        return open(name);
    }
}
