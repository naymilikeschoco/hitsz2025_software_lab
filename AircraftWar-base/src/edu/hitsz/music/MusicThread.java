package edu.hitsz.music;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.UnsupportedAudioFileException;

public class MusicThread extends Thread {
    //音频文件名
    private String filename;
    private AudioFormat audioFormat;
    private byte[] samples;
    private volatile boolean isPlaying = false;
    private volatile boolean isLoop = false;
    private SourceDataLine dataLine;

    public MusicThread(String filename) {
        this.filename = filename;
        reverseMusic();
    }

    public MusicThread(String filename, boolean loop) {
        this.filename = filename;
        this.isLoop = loop;
        reverseMusic();
    }

    public void reverseMusic() {
        try {
            AudioInputStream stream = AudioSystem.getAudioInputStream(new File(filename));
            audioFormat = stream.getFormat();
            samples = getSamples(stream);
            stream.close();
        } catch (UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

    public byte[] getSamples(AudioInputStream stream) {
        int size = (int) (stream.getFrameLength() * audioFormat.getFrameSize());
        byte[] samples = new byte[size];
        DataInputStream dataInputStream = new DataInputStream(stream);
        try {
            dataInputStream.readFully(samples);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return samples;
    }

    public void play(InputStream source) {
        int size = (int) (audioFormat.getFrameSize() * audioFormat.getSampleRate());
        byte[] buffer = new byte[size];

        DataLine.Info info = new DataLine.Info(SourceDataLine.class, audioFormat);
        try {
            dataLine = (SourceDataLine) AudioSystem.getLine(info);
            dataLine.open(audioFormat, size);
        } catch (LineUnavailableException e) {
            e.printStackTrace();
            return;
        }

        dataLine.start();
        isPlaying = true;

        try {
            do {
                source.reset(); // 重置流到开始位置
                int numBytesRead = 0;

                while (isPlaying && numBytesRead != -1) {
                    numBytesRead = source.read(buffer, 0, buffer.length);
                    if (numBytesRead != -1) {
                        dataLine.write(buffer, 0, numBytesRead);
                    }
                }

            } while (isPlaying && isLoop); // 如果是循环模式且仍在播放，则继续循环

        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            if (dataLine != null) {
                dataLine.drain();
                dataLine.close();
            }
            isPlaying = false;
        }
    }

    /**
     * 停止播放音乐
     */
    public void stopMusic() {
        isPlaying = false;
        if (dataLine != null) {
            dataLine.stop();
            dataLine.close();
        }
        this.interrupt(); // 中断线程
    }

    /**
     * 检查是否正在播放
     */
    public boolean isPlaying() {
        return isPlaying;
    }

    @Override
    public void run() {
        InputStream stream = new ByteArrayInputStream(samples);
        play(stream);
    }
}