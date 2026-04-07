package javax.microedition.media;

import java.io.InputStream;

/**
 * J2ME Manager stub for Android porting.
 * Phase 2: Will create MediaPlayer or SoundPool instances.
 */
public class Manager {

    public static Player createPlayer(InputStream stream, String type) throws Exception {
        // Phase 2: detect type ("audio/mpeg", "audio/midi", etc.)
        //          and create appropriate Android audio player
        return new StubPlayer();
    }

    public static Player createPlayer(String uri) throws Exception {
        // Phase 2: open URI-based audio resource
        return new StubPlayer();
    }

    // Minimal no-op player used as a compile-time stub
    private static class StubPlayer implements Player {
        public void realize() {}
        public void prefetch() {}
        public void start() {}
        public void stop() {}
        public void close() {}
        public void deallocate() {}
        public Object getControl(String controlType) { return null; }
        public long getMediaTime() { return 0; }
        public void setMediaTime(long now) {}
        public long getDuration() { return 0; }
        public int getState() { return CLOSED; }
        public void setLoopCount(int count) {}
    }
}
