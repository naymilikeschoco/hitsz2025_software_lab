package edu.hitsz.tools;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.strategy.ShootStraight;
import edu.hitsz.strategy.ShootStrategy;

import java.util.concurrent.atomic.AtomicBoolean;

public class FireManager {
    private AtomicBoolean isActive = new AtomicBoolean(false);
    private long duration;

    public FireManager(long duration) {
        this.duration = duration;
    }

    public void activate(HeroAircraft hero, ShootStrategy strategy) {
        isActive.set(true);

        // 启动定时失效任务
        Runnable fireTrigger = () -> {
            try {
                hero.setStrategy(strategy);
                Thread.sleep(duration);
                isActive.set(false);
                hero.setStrategy(new ShootStraight());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
        new Thread(fireTrigger, "道具触发器").start();
    }
}