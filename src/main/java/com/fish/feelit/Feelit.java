package com.fish.feelit;// TODO: 完善JavaDoc注释
// TODO: 1.命令行生成phyobj对象，更改物理量 --> 2.外部脚本（批处理指令）生成
// TODO: 将场类实例推入数组，存储在world.context对象供PhyObj.setup使用

// TODO:写UI
//          Q1: 另开窗口，线程通讯 or opengl立即模式写UI&动画?



import com.fish.feelit.gameobj.World;import com.fish.feelit.gameobj.phyobj.Particle;
import com.fish.feelit.util.log.Logger;

import java.util.ArrayList;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;

/**
 * <h1>悟理 Feelit</h1>
 * <q>> Don't try to understand it.Feel it.    ----<i>TENET</i></q>
 */
public class Feelit implements Runnable {
    @Override
    public void run() {
        Logger logger = new Logger();

        World world =  new World();
        long window = world.getWindow();

        ArrayList<Particle> pars = new ArrayList<>();
        pars.add(new Particle("A",0.0D, 0.0D, 0.1D, 0.0D, 1.0f, 0.2D, 0.3D, 1.0f, 0.0f, 0.0f));
        pars.add(new Particle("B",-1.0D, 0.0D, 0.0D, 0.0D, 1.0f, 0.2D, 0.2D, 0.0f, 1.0f, 0.0f));



        long tick = 1;
        byte tickPerSecond = 20;
        double dt = 1f/tickPerSecond;
        while (!glfwWindowShouldClose(window)) {
            glfwPollEvents();
            // ESC退出
            if (glfwGetKey(window, GLFW_KEY_ESCAPE) == GLFW_TRUE) {
                glfwSetWindowShouldClose(window, true);
            }

            glColor3f(0.0f, 0.0f, 0.0f);

            for(Particle par : pars) {
                par.update(dt);
                par.draw();
            }

            glfwSwapBuffers(window);
            tick++;
        }
    }

    public static void main() {
        new Thread(new Feelit()).start();
    }
}
