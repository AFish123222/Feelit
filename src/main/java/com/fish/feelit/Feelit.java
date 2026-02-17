package com.fish.feelit;// TODO: 完善JavaDoc注释
// TODO: 1.命令行生成phyobj对象，更改物理量 --> 2.外部脚本（批处理指令）生成
// TODO: 将场类实例推入数组，存储在world.context对象供PhyObj.setup使用

// TODO:写UI
//          Q1: 另开窗口，线程通讯 or opengl立即模式写UI&动画?



import com.fish.feelit.gameobj.Camera2d;
import com.fish.feelit.gameobj.World;
import com.fish.feelit.gameobj.phyobj.field.UniformElectricField;
import com.fish.feelit.gameobj.phyobj.particle.Particle;
import com.fish.feelit.util.log.Logger;

import java.util.ArrayList;

import static java.lang.Math.PI;
import static java.lang.Math.random;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;

/**
 * <h1>悟理 Feelit</h1>
 * <q>> Don't try to understand it.Feel it.    ----<i>TENET</i></q>
 * <p></p>
 * 没错，README在这 :D <br>
 * <p></p>
 * 本项目起于2026.2.11，Fish太菜配不好cpp环境，所以用了lwjgl<br>
 * 受B站各物理动画启发，开发了这个Feelit<br>
 * <p>
 * 上手实验是人理解效率最高、印象最深的学习方式，<br>
 * 虽然大多数人没条件也没心情，<br>
 * 无妨，你当然可以像玩游戏一样在Feelit见证粒子撒欢，以他们自己的方式<br>
 * 你也可以抱着严谨的态度写方程列数据<br>
 * 如果你是一位老师，这些如此直观的动画当然好于黑板上的死物块<br>
 * <p>
 * 我会在以后留出模组接口，欢迎大家一起构建这一方游戏天地<br>
 * <p></p>
 * 这是作者的练手项目，我会尽量保证JavaDoc完整<br>
 * 但可能架构惨不忍睹... <br>
 * 欢迎各位已经参与工业级项目的大佬指点，不尽感激<br>
 */
public class Feelit implements Runnable {
    /**
     * <h4>主类的日志器</h4>
     */
    private static final Logger logger = new Logger();

    /**
     * <h4>主函数<==>main()</h4>
     */
    @Override
    public void run() {
        World world =  new World();
        long window = world.getWindow();

        // 临时作注册表register //registry需要getParByName()
        //--------//粒子
        ArrayList<Particle> pars = new ArrayList<>();
        pars.add(new Particle(
                "A",
                random()*2, random()*0.5f,
                1.0D, random()/2,
                2.0f,
                0.2D,
                0.1D,
                1.0f,0.0f,0.0f,
                50
        ));
        pars.add(new Particle(
                "B",
                -1.0D, 0.0D,
                0.0D, 0.0D,
                2.0f,
                0.2D,
                0.2D,
                0.0f, 1.0f, 0.0f,
                100
        ));
        //--------//电场
        ArrayList<UniformElectricField> uniformElectricFields = new ArrayList<>();
        uniformElectricFields.add(
                new UniformElectricField("UElecFieldA", 0.05f, 90)
        );

        Camera2d mainCamera = new Camera2d(
                "mainCamera",
                200D,300D,
                0D, 0D,
                1f,
                0.1f
        );

        int[][] bitmapTextUpperA = {
                {0,0,1,1},
                {0,1,0,1},
                {1,0,0,1},
                {1,1,1,1},
                {1,0,0,1}
        };

        long tick = 1;
        float tickPerSecond = 5f;
        Boolean isBinding = false;

        // 启用Alpha混合
        glEnable(GL_BLEND);
        glBlendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA);
        // 主循环
        while (!glfwWindowShouldClose(window)) {


            double dt = 1f/tickPerSecond;

            glfwPollEvents();
            // ESC -> 退出
            if (glfwGetKey(window, GLFW_KEY_ESCAPE) == GLFW_TRUE) {
                glfwSetWindowShouldClose(window, true);
            }
            // 左CTRL & 数字小键盘+  -> zoom+
            if (
                    glfwGetKey(window, GLFW_KEY_LEFT_CONTROL) == GLFW_TRUE
                            &&
                    glfwGetKey(window, GLFW_KEY_KP_ADD) == GLFW_TRUE
            ) {
                mainCamera.setZoom(mainCamera.getZoom()*1.05f);
            }
            // 左CTRL & 数字小键盘-  -> zoom-
            if (
                    glfwGetKey(window, GLFW_KEY_LEFT_CONTROL) == GLFW_TRUE
                            &&
                            glfwGetKey(window, GLFW_KEY_KP_SUBTRACT) == GLFW_TRUE
            ) {
                mainCamera.setZoom(mainCamera.getZoom()/1.05f);
            }
            // 左CTRL & 方向左  ==> tickPerSecond-
            if (
                    glfwGetKey(window, GLFW_KEY_LEFT_CONTROL) == GLFW_TRUE
                            &&
                    glfwGetKey(window, GLFW_KEY_LEFT) == GLFW_TRUE
            ) {
                tickPerSecond *= 1.01f;
            }
            // 左CTRL & 方向右  ==> tickPerSecond+
            if (
                    glfwGetKey(window, GLFW_KEY_LEFT_CONTROL) == GLFW_TRUE
                            &&
                    glfwGetKey(window, GLFW_KEY_RIGHT) == GLFW_TRUE
            ) {
                tickPerSecond /= 1.01f;
            }
            // SPACE  ==> 暂停
            if (
                    glfwGetKey(window, GLFW_KEY_SPACE) == GLFW_TRUE
            ) {
                    dt = 0;
            }
            // 左ALT & +  ==> 绑定
            if (
                    glfwGetKey(window, GLFW_KEY_LEFT_ALT) == GLFW_TRUE
                        &
                    glfwGetKey(window, GLFW_KEY_KP_ADD) == GLFW_TRUE
            ) {
                    isBinding = true;
            }
            // 左ALT & -  ==> 绑定
            if (
                    glfwGetKey(window, GLFW_KEY_LEFT_ALT) == GLFW_TRUE
                        &
                    glfwGetKey(window, GLFW_KEY_KP_SUBTRACT) == GLFW_TRUE
            ) {
                    isBinding = false;
            }


            glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
            glClearColor(0, 0, 0, 1);

//                // draw bitmap "A"
//                glColor3f(0f, 0f, 1.0f);
//                for (int r = -1; r < 4 ;) {
//                    r++;
//                    for (int c = -1; c < 3;) {
//                        c++;
//                        if (bitmapTextUpperA[4-r][c] == 1) {
//                            float x = c;
//                            float y = r;
//                            glPointSize(50f);
//                            glColor3f(1,1,0);
//                            glBegin(GL_POINTS);
//                            glVertex2f(x,y);
//                            glEnd();
//                        }
//                    }
//                }
            mainCamera.drawInit();

            glColor3f(1.0f, 1.0f, 1.0f);
            glBegin(GL_LINES);
                glVertex2f(-1f,0f);
                glVertex2f(1f,0f);
                glVertex2f(0f,0f);
                glVertex2f(0f,-1f);
                glVertex2f(0f,1f);
                glVertex2f(0f,0f);
            glEnd();
            if (isBinding) {
                mainCamera.setPosition(
                        pars.getFirst().getX(),
                        pars.getFirst().getY()
                );
            }
            else {
                mainCamera.setPosition(0,3);
            }

            //绑定parA
            for(Particle par : pars) {
                pars = par.update(dt, (ArrayList<Particle>) pars.clone(), (ArrayList<UniformElectricField>) uniformElectricFields.clone());
                par.drawParticle();
                par.drawTrace();
                par.drawVelocity();
            }

            glfwSwapBuffers(window);
            tick++;
        }
    }

    private void init() {}
    private void loop() {
            // 主循环在这
            // 架构有问题，先不动
    }
    private void cleanup() {}

    public static void main() {
        new Thread(new Feelit()).start();
    }
}
