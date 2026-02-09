package edu.hitsz.aircraft;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TestDecreaseHp {

    @Test
    void decreaseHp() {
        HeroAircraft hero = HeroAircraft.getHeroAircraft(100, 100, 0, 0, 100);

        int initialHp = hero.getHp();
        System.out.println("初始生命值: " + initialHp);

        // 扣除正常血量
        hero.decreaseHp(30);
        int currentHp = hero.getHp();
        System.out.println("扣除30点生命值后: " + currentHp);
        if (currentHp == 70) {
            System.out.println("✓ 正常扣血测试通过");
        } else {
            System.out.println("✗ 正常扣血测试失败，期望: 70, 实际: " + currentHp);
        }

        hero.decreaseHp(-60);
        currentHp = hero.getHp();
        System.out.println("加60点生命值后: " + currentHp);
        if (currentHp == 100) {
            System.out.println("✓ 正常回血测试通过");
        } else {
            System.out.println("✗ 正常回血测试失败，期望: 100, 实际: " + currentHp);
        }

        hero.decreaseHp(120);
        currentHp = hero.getHp();
        System.out.println("扣120点生命值后: " + currentHp);
        if (currentHp == 0) {
            System.out.println("✓ 正常没命测试通过");
        } else {
            System.out.println("✗ 正常没命测试失败，期望: 0, 实际: " + currentHp);
        }
    }
}