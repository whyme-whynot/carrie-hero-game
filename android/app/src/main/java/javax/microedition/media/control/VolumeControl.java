package javax.microedition.media.control;

/**
 * J2ME VolumeControl stub for Android porting.
 * Phase 2: Will delegate to MediaPlayer.setVolume() or SoundPool volume.
 */
public interface VolumeControl {

    int getLevel();

    void setLevel(int level);

    boolean isMuted();

    void setMute(boolean mute);
}
