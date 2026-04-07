package javax.microedition.midlet;

/**
 * J2ME MIDlet stub for Android porting.
 *
 * Phase 1: Compile-time stub only.
 * Phase 2: Will be replaced by AndroidMIDletAdapter that delegates
 *           to MainActivity lifecycle methods.
 */
public abstract class MIDlet {

    protected abstract void startApp();

    protected abstract void pauseApp();

    protected abstract void destroyApp(boolean unconditional);

    public final void notifyDestroyed() {
        // Phase 2: will call Activity.finish()
    }

    public final void notifyPaused() {
        // Phase 2: will call Activity pause logic
    }

    public final String getAppProperty(String key) {
        // Phase 2: will read from AndroidManifest meta-data
        return null;
    }

    public final boolean platformRequest(String url) {
        // Phase 2: will use Intent to open URL
        return false;
    }
}
