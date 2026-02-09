package edu.hitsz.music;

/**
 * 音乐管理器，统一管理游戏中的所有音效
 */
public class MusicManager {
    private static MusicThread bgmThread;      // 背景音乐
    private static MusicThread bossBgmThread;  // Boss背景音乐
    private static int musicEnabled = 0; // 音效开关
    private static final int ON = 0;

    /**
     * 播放背景音乐（循环）
     */
    public static void playBackgroundMusic() {
        if (musicEnabled != ON) return;

        stopBackgroundMusic(); // 先停止之前的背景音乐

        bgmThread = new MusicThread("src/videos/bgm.wav", true);
        bgmThread.start();
    }

    /**
     * 停止背景音乐
     */
    public static void stopBackgroundMusic() {
        if (bgmThread != null && bgmThread.isPlaying()) {
            bgmThread.stopMusic();
        }
    }

    /**
     * 播放Boss背景音乐（循环）
     */
    public static void playBossMusic() {
        if (musicEnabled != ON) return;

        stopBossMusic(); // 先停止之前的Boss音乐

        bossBgmThread = new MusicThread("src/videos/bgm_boss.wav", true);
        bossBgmThread.start();
    }

    /**
     * 停止Boss背景音乐
     */
    public static void stopBossMusic() {
        if (bossBgmThread != null && bossBgmThread.isPlaying()) {
            bossBgmThread.stopMusic();
        }
    }

    /**
     * 播放音效（一次性）
     */
    public static void playSoundEffect(String soundFile) {
        if (musicEnabled != ON) return;

        MusicThread soundThread = new MusicThread(soundFile, false);
        soundThread.start();
    }

    /**
     * 设置音效开关
     */
    public static void setMusicEnabled(int enabled) {
        musicEnabled = enabled;
        if (enabled != ON) {
            // 如果关闭音效，停止所有音乐
            stopBackgroundMusic();
            stopBossMusic();
        }
    }

    /**
     * 游戏结束时调用，停止所有音乐
     */
    public static void stopAllMusic() {
        stopBackgroundMusic();
        stopBossMusic();
    }
}