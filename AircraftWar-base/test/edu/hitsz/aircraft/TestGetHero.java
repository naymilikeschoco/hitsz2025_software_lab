package edu.hitsz.aircraft;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static edu.hitsz.aircraft.HeroAircraft.getHeroAircraft;
import static org.junit.jupiter.api.Assertions.*;

class TestGetHero {

    @Test
    @DisplayName("getHero test")
    void getHeroAircraft() {
        // 获取第一个实例
        HeroAircraft hero1 = HeroAircraft.getHeroAircraft(100, 500, 0, 0, 100);
        // 获取第二个实例（应该返回同一个实例）
        HeroAircraft hero2 = HeroAircraft.getHeroAircraft(200, 600, 5, 5, 200);

        // 验证是否是同一个实例
        if (hero1 == hero2) {
            System.out.println("✓ 单例模式测试通过 - 两个引用指向同一个对象");
        } else {
            System.out.println("✗ 单例模式测试失败 - 创建了不同的实例");
        }

        // 验证属性是否被覆盖
        System.out.println("英雄机生命值: " + hero1.getHp() + " (应该是第一次创建的100)");
        System.out.println();
    }
}