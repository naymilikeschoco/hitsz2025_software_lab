package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TestShoot {

    @Test
    void shoot() {
        HeroAircraft hero = HeroAircraft.getHeroAircraft(200, 500, 0, 10, 100);

        // 测试单发射击
        List<BaseBullet> bullets = hero.shoot();
        System.out.println("单发模式发射子弹数量: " + bullets.size());
        assertEquals(1, bullets.size());

        // 验证子弹属性
        if (!bullets.isEmpty()) {
            BaseBullet bullet = bullets.get(0);
            System.out.println("子弹类型: " + bullet.getClass().getSimpleName());
            System.out.println("子弹位置: (" + bullet.getLocationX() + ", " + bullet.getLocationY() + ")");
            System.out.println("子弹速度: (0, " + bullet.getSpeedY() + ")");

        }
    }
}