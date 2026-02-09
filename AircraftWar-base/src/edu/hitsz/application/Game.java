package edu.hitsz.application;

import edu.hitsz.RankTable;
import edu.hitsz.StartMenu;
import edu.hitsz.aircraft.*;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.dao.RankingDaoImpl;
import edu.hitsz.enemyFactory.*;
import edu.hitsz.music.MusicManager;
import edu.hitsz.tools.BaseTool;
import edu.hitsz.tools.BombSupply;
import edu.hitsz.tools.Observer;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

import static edu.hitsz.aircraft.HeroAircraft.getHeroAircraft;

/**
 * 游戏主面板，游戏启动
 *
 * @author hitsz
 */
public abstract class Game extends JPanel {
    // ? 概率生成精英(包括超级）敌机（难度设置
    protected static int ELITE_ENEMY_PROBABILITY;
    // ? 概率生成超级精英敌机
    protected static int ELITEPLUS_ENEMY_PROBABILITY;
    //生成Boss敌机的阈值?
    protected static int bossGenerationScore;

    protected int difficultyLevel = 1;
    protected long gameStartTime;
    protected long lastDifficultyUpdateTime;
    protected static final long DIFFICULTY_UPDATE_INTERVAL = 30000; // 30秒提升一次难度
    // 难度参数（可在子类中重写）
    protected double eliteProbabilityIncreaseRate;
    protected double elitePlusProbabilityIncreaseRate;
//    protected double enemySpeedIncreaseRate = 1.05;
    protected double enemyHpIncreaseRate = 1.1;
    protected int cycleDurationDecrease = 10;

    protected int enemyHp = 30;
    protected int enemyPlusHp = 60;

    private int backGroundTop = 0;

    /**
     * Scheduled 线程池，用于任务调度
     */
    private final ScheduledExecutorService executorService;

    private RankingDaoImpl rankingDao;

    /**
     * 时间间隔(ms)，控制刷新频率
     */
    private int timeInterval = 40;

    private final HeroAircraft heroAircraft;
    private final List<AbstractAircraft> enemyAircrafts;
    private final List<BaseBullet> heroBullets;
    private final List<BaseBullet> enemyBullets;
    private final List<BaseTool> tools;

    /**
     * 屏幕中出现的敌机最大数量
     */
    protected static int enemyMaxNumber;

    /**
     * 当前得分
     */
    private int score = 0;
    /**
     * 当前时刻
     */
    private int time = 0;

    /**
     * 周期（ms)
     * 指示子弹的发射、敌机的产生频率
     */
    protected static int cycleDuration;
    private int cycleTime = 0;

    /**
     * 游戏结束标志
     */
    private boolean gameOverFlag = false;

    public Game() {
        heroAircraft = getHeroAircraft(
                Main.WINDOW_WIDTH / 2,
                Main.WINDOW_HEIGHT - ImageManager.HERO_IMAGE.getHeight() ,
                0, 0, 10000);

        enemyAircrafts = new LinkedList<>();
        heroBullets = new LinkedList<>();
        enemyBullets = new LinkedList<>();
        tools = new LinkedList<>();
        rankingDao = new RankingDaoImpl();

        /**
         * Scheduled 线程池，用于定时任务调度
         * 关于alibaba code guide：可命名的 ThreadFactory 一般需要第三方包
         * apache 第三方库： org.apache.commons.lang3.concurrent.BasicThreadFactory
         */
        this.executorService = new ScheduledThreadPoolExecutor(1,
                new BasicThreadFactory.Builder().namingPattern("game-action-%d").daemon(true).build());

        //启动英雄机鼠标监听
        new HeroController(this, heroAircraft);

        this.gameStartTime = System.currentTimeMillis();
        this.lastDifficultyUpdateTime = gameStartTime;

    }

    /**
     * 检查并更新难度
     */
    protected void checkAndUpdateDifficulty() {
        long currentTime = System.currentTimeMillis();
        long elapsedTime = currentTime - lastDifficultyUpdateTime;

        if (elapsedTime >= DIFFICULTY_UPDATE_INTERVAL) {
            increaseDifficulty();
            lastDifficultyUpdateTime = currentTime;
        }
    }

    /**
     * 提升难度
     */
    protected abstract void increaseDifficulty();

    /**
     * 打印难度信息
     */
    protected abstract void printDifficultyInfo();

    /**
     * 游戏启动入口，执行游戏逻辑
     */
    public void action() {

        // 开始播放背景音乐
        MusicManager.playBackgroundMusic();

        // 定时任务：绘制、对象产生、碰撞判定、击毁及结束判定
        Runnable task = () -> {

            time += timeInterval;

            // 检查并更新难度
            checkAndUpdateDifficulty();

            // 周期性执行（控制频率）
            if (timeCountAndNewCycleJudge()) {
                System.out.println(time);
                // 新敌机产生
                if (enemyAircrafts.size() < enemyMaxNumber) {
                    Random random = new Random();
                    int rand = random.nextInt(100);

                    if (rand < ELITEPLUS_ENEMY_PROBABILITY) {
                        // 生成超级精英敌机
                        EnemyFactory enemyFactory = new CreateElitePlus();
                        enemyAircrafts.add(enemyFactory.createEnemy(
                                (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.ELITEPLUS_ENEMY_IMAGE.getWidth())),
                                (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
                                1,
                                7,
                                enemyPlusHp
                        ));
                    }else if (rand < ELITE_ENEMY_PROBABILITY) {
                        // 生成精英敌机
                        EnemyFactory enemyFactory = new CreateElite();
                        enemyAircrafts.add(enemyFactory.createEnemy(
                                (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.ELITE_ENEMY_IMAGE.getWidth())),
                                (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
                                1,
                                8,
                                enemyHp
                        ));
                    } else {
                        // 生成普通敌机
                        EnemyFactory enemyFactory = new CreateMob();
                        enemyAircrafts.add(enemyFactory.createEnemy(
                                (int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
                                (int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
                                0,
                                10,
                                enemyHp
                        ));
                    }
                }

                // 飞机射出子弹
                shootAction();
            }

            // BOSS生成检查（每帧都检查）
            if (score % bossGenerationScore == 0 && score != 0) {
                generateBoss(enemyAircrafts);
            }

            // 子弹移动
            bulletsMoveAction();

            // 飞机移动
            aircraftsMoveAction();

            //道具移动
            toolsMoveAction();

            // 撞击检测
            crashCheckAction();

            // 后处理
            postProcessAction();

            //每个时刻重绘界面
            repaint();

            // 游戏结束检查英雄机是否存活
            if (heroAircraft.getHp() <= 0) {
                // 游戏结束
                executorService.shutdown();
                gameOverFlag = true;
                System.out.println("Game Over!");
                gameOver();
            }

        };

        /**
         * 以固定延迟时间进行执行
         * 本次任务执行完成后，需要延迟设定的延迟时间，才会执行新的任务
         */
        executorService.scheduleWithFixedDelay(task, timeInterval, timeInterval, TimeUnit.MILLISECONDS);

    }

    /**
     * 生成BOSS敌机
     */
    public abstract void generateBoss(List<AbstractAircraft> enemyAircrafts);


    //***********************
    //      Action 各部分
    //***********************

    private boolean timeCountAndNewCycleJudge() {
        cycleTime += timeInterval;
        if (cycleTime >= cycleDuration) {
            // 跨越到新的周期
            cycleTime %= cycleDuration;
            return true;
        } else {
            return false;
        }
    }

    private void shootAction() {
        // TODO 敌机射击
        for (AbstractAircraft enemy : enemyAircrafts) {
            // 只有存活的敌机才能射击
            if (!enemy.notValid()) {
                List<BaseBullet> bullets = enemy.executeStrategy();
                if (bullets != null) {
                    enemyBullets.addAll(bullets);
                }
            }
        }

        // 英雄射击
        heroBullets.addAll(heroAircraft.executeStrategy());
//        MusicManager.playSoundEffect("src/videos/bullet.wav");
    }

    private void bulletsMoveAction() {
        for (BaseBullet bullet : heroBullets) {
            bullet.forward();
        }
        for (BaseBullet bullet : enemyBullets) {
            bullet.forward();
        }
    }

    private void aircraftsMoveAction() {
        for (AbstractAircraft enemyAircraft : enemyAircrafts) {
            enemyAircraft.forward();
        }
    }

    private void toolsMoveAction() {
        for (BaseTool tool : tools) {
            tool.forward();
        }
    }


    /**
     * 碰撞检测：
     * 1. 敌机攻击英雄
     * 2. 英雄攻击/撞击敌机
     * 3. 英雄获得补给
     */
    private void crashCheckAction() {
        // TODO 敌机子弹攻击英雄
        for (BaseBullet bullet : enemyBullets) {
            if (bullet.notValid()) {
                continue;
            }
            // 检查子弹是否击中英雄
            if (!heroAircraft.notValid() && heroAircraft.crash(bullet)) {
                // 英雄机被击中，损失生命值
                heroAircraft.decreaseHp(bullet.getPower());
                bullet.vanish(); // 子弹消失
            }
        }

        // 英雄子弹攻击敌机
        for (BaseBullet bullet : heroBullets) {
            if (bullet.notValid()) {
                continue;
            }
            for (AbstractAircraft enemyAircraft : enemyAircrafts) {
                if (enemyAircraft.notValid()) {
                    // 已被其他子弹击毁的敌机，不再检测
                    // 避免多个子弹重复击毁同一敌机的判定
                    continue;
                }
                if (enemyAircraft.crash(bullet)) {
                    MusicManager.playSoundEffect("src/videos/bullet_hit.wav");
                    // 敌机撞击到英雄机子弹
                    // 敌机损失一定生命值
                    enemyAircraft.decreaseHp(bullet.getPower());
                    bullet.vanish();
                    if (enemyAircraft.notValid()) {
                        // TODO 获得分数，产生道具补给
                        // 检查是否掉落道具
                        if (enemyAircraft instanceof EliteEnemy) {
                            BaseTool droppedTool = ((EliteEnemy) enemyAircraft).leftTool();
                            if (droppedTool != null) tools.add(droppedTool); // 将道具添加到集合
                        } else if (enemyAircraft instanceof ElitePlusEnemy) {
                            BaseTool droppedTool = ((ElitePlusEnemy) enemyAircraft).leftTool();
                            if (droppedTool != null) tools.add(droppedTool); // 将道具添加到集合
                        } else if (enemyAircraft instanceof BossEnemy) {
                            Random random = new Random();
                            int toolNum = random.nextInt(4); // 0~3
                            switch (toolNum) {
                                case 1:
                                    BaseTool droppedTool = ((BossEnemy) enemyAircraft).leftTool();
                                    tools.add(droppedTool);
                                    break;
                                case 2:
                                    for (int i=0;i<2;i++){
                                        BaseTool dropDoubleTool = ((BossEnemy) enemyAircraft).leftTool();
                                        tools.add(dropDoubleTool);
                                    }
                                    break;
                                case 3:
                                    for (int i=0;i<3;i++){
                                        BaseTool dropTripleTool = ((BossEnemy) enemyAircraft).leftTool();
                                        tools.add(dropTripleTool);
                                    }
                                    break;
                                default:
                                    break;
                            }
                        }

                        score += 100;
                    }
                }
                // 英雄机 与 敌机 相撞，均损毁
                if (enemyAircraft.crash(heroAircraft) || heroAircraft.crash(enemyAircraft)) {
                    enemyAircraft.vanish();
                    heroAircraft.decreaseHp(Integer.MAX_VALUE);
                }
            }
        }

        // Todo: 我方获得道具，道具生效
        Iterator<BaseTool> toolIterator = tools.iterator();
        while (toolIterator.hasNext()) {
            BaseTool tool = toolIterator.next();
            if (tool.notValid()) {
                toolIterator.remove();
                continue;
            }
            if (!heroAircraft.notValid() && heroAircraft.crash(tool)) {
                MusicManager.playSoundEffect("src/videos/get_supply.wav");
                if (tool instanceof BombSupply){
                    for (AbstractAircraft enemyAircraft : enemyAircrafts) {
                        if (enemyAircraft instanceof MobEnemy || enemyAircraft instanceof EliteEnemy){
                            ((BombSupply) tool).addObserver((Observer) enemyAircraft);
                            if(!(enemyAircraft.notValid()) ) {
                                score += 100; //炸弹使这二者坠毁，加分
                            }
                        }else if (enemyAircraft instanceof ElitePlusEnemy){
                            ((BombSupply) tool).addObserver((Observer) enemyAircraft);
                        }
                    }
                    for (BaseBullet bullet : enemyBullets) {
                        ((BombSupply) tool).addObserver((Observer) bullet);
                    }
                }
                tool.applyEffect(heroAircraft); // 道具生效
                toolIterator.remove();
            }
        }
    }

    /**
     * 后处理：
     * 1. 删除无效的子弹
     * 2. 删除无效的敌机
     * <p>
     * 无效的原因可能是撞击或者飞出边界
     */
    private void postProcessAction() {
        enemyBullets.removeIf(AbstractFlyingObject::notValid);
        heroBullets.removeIf(AbstractFlyingObject::notValid);
        enemyAircrafts.removeIf(AbstractFlyingObject::notValid);
        tools.removeIf(AbstractFlyingObject::notValid);
    }

    public void gameOver() {

        // 停止所有音乐
        MusicManager.stopAllMusic();

        // 播放游戏结束音效
        MusicManager.playSoundEffect("src/videos/game_over.wav");

        String playerName = GameOverDialog.showGameOverDialog(score);
        // 添加新记录
        rankingDao.addRanking(playerName, score);

        // 关闭游戏窗口
        JFrame parentFrame = getParentFrame();
        if (parentFrame != null) {
            parentFrame.dispose();
        }

        showEndWindow();
    }

    public abstract void showEndWindow();

    /**
     * 获取父窗口（游戏主窗口）
     */
    private JFrame getParentFrame() {
        Container parent = this.getParent();
        while (parent != null) {
            if (parent instanceof JFrame) {
                return (JFrame) parent;
            }
            parent = parent.getParent();
        }
        return null;
    }


    //***********************
    //      Paint 各部分
    //***********************

    /**
     * 重写paint方法
     * 通过重复调用paint方法，实现游戏动画
     *
     * @param  g
     */
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Image image = selectImage();
        // 绘制背景,图片滚动
        g.drawImage(image, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
        g.drawImage(image, 0, this.backGroundTop, null);
        this.backGroundTop += 1;
        if (this.backGroundTop == Main.WINDOW_HEIGHT) {
            this.backGroundTop = 0;
        }

        // 先绘制子弹，后绘制飞机
        // 这样子弹显示在飞机的下层
        paintImageWithPositionRevised(g, enemyBullets);
        paintImageWithPositionRevised(g, heroBullets);
        paintImageWithPositionRevised(g, tools);

        paintImageWithPositionRevised(g, enemyAircrafts);

        g.drawImage(ImageManager.HERO_IMAGE, heroAircraft.getLocationX() - ImageManager.HERO_IMAGE.getWidth() / 2,
                heroAircraft.getLocationY() - ImageManager.HERO_IMAGE.getHeight() / 2, null);

        //绘制得分和生命值
        paintScoreAndLife(g);

    }

    public abstract Image selectImage();

    private void paintImageWithPositionRevised(Graphics g, List<? extends AbstractFlyingObject> objects) {
        if (objects.size() == 0) {
            return;
        }

        for (AbstractFlyingObject object : objects) {
            BufferedImage image = object.getImage();
            assert image != null : objects.getClass().getName() + " has no image! ";
            g.drawImage(image, object.getLocationX() - image.getWidth() / 2,
                    object.getLocationY() - image.getHeight() / 2, null);
        }
    }

    private void paintScoreAndLife(Graphics g) {
        int x = 10;
        int y = 25;
        g.setColor(new Color(16711680));
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.drawString("SCORE:" + this.score, x, y);
        y = y + 20;
        g.drawString("LIFE:" + this.heroAircraft.getHp(), x, y);
    }


}
