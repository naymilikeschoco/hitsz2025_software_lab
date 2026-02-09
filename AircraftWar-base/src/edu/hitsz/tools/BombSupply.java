package edu.hitsz.tools;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.music.MusicManager;

import java.util.LinkedList;
import java.util.List;

public class BombSupply extends BaseTool {
    private List<Observer> observerList = new LinkedList<>();

    public BombSupply(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    public void addObserver(Observer observer) {
        observerList.add(observer);
    }

    public void removeObserver(Observer observer) {
        observerList.remove(observer);
    }

    public void notifyAllObs() {
        for (Observer observer : observerList) {
            observer.update();
        }
    }

    @Override
    public void applyEffect(HeroAircraft hero) {
        MusicManager.playSoundEffect("src/videos/bomb_explosion.wav");
        notifyAllObs();
    }
}