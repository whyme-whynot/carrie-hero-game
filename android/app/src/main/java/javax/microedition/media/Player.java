package javax.microedition.media;

/**
 * J2ME Player stub for Android porting.
 * Phase 2: Will wrap android.media.MediaPlayer (BGM)
 *           or android.media.SoundPool (SFX).
 */
public interface Player {

    int UNREALIZED = 100;
    int REALIZED   = 200;
    int PREFETCHED = 300;
    int STARTED    = 400;
    int CLOSED     = 0;

    void realize() throws Exception;

    void prefetch() throws Exception;

    void start() throws Exception;

    void stop() throws Exception;

    void close();

    void deallocate();

    Object getControl(String controlType);

    long getMediaTime();

    void setMediaTime(long now) throws Exception;

    long getDuration();

    int getState();

    void setLoopCount(int count);
}
