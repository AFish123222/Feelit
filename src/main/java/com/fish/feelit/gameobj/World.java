package com.fish.feelit.gameobj;

import org.lwjgl.opengl.GL;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.glfw.GLFW.GLFW_FALSE;
import static org.lwjgl.glfw.GLFW.GLFW_RESIZABLE;
import static org.lwjgl.glfw.GLFW.GLFW_TRUE;
import static org.lwjgl.glfw.GLFW.GLFW_VISIBLE;
import static org.lwjgl.glfw.GLFW.glfwCreateWindow;
import static org.lwjgl.glfw.GLFW.glfwMakeContextCurrent;
import static org.lwjgl.glfw.GLFW.glfwShowWindow;
import static org.lwjgl.glfw.GLFW.glfwSwapInterval;
import static org.lwjgl.glfw.GLFW.glfwWindowHint;
import static org.lwjgl.opengl.GL11.glViewport;

/**
 * <h1>世界对象类World</h1>
 * 持有：窗口指针 || 基本物理量 || 世界上下文
 * **/
public class World {
        private  final long window;

        public static float g = 0.1f;

        private Context worldContext;

        /**
         * World的构造方法<br>
         * ---<br>
         * 初始化GLFW、创建窗口、初始化gl上下文、绑定了窗口大小调整的Callback函数
         */
        public World(){
                initializeGLFW();
                this.window = createWindow();
                setupAndInitializeOpenGLContext();
                setFramebufferSizeCallback();
        }

        public void setG(float gValue) {
                if(gCanBeChanged()) {
                        g = gValue;
                }
        }

        public void setWorldContext(Context worldContext) {
                this.worldContext = worldContext;
        }

        public Context getWorldContext() {
                return worldContext;
        }

        public long getWindow() {
                return window;
        }

        private void setFramebufferSizeCallback() {
                glfwSetFramebufferSizeCallback(window, (window, width, height) -> {
                        glViewport(0, 0, width, height);
                });
        }

        private static void initializeGLFW() {
                if (!glfwInit()) {
                        throw new IllegalStateException("Unable to initialize GLFW");
                }

                glfwDefaultWindowHints();
                glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
                glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        }

        private static long createWindow() {
                long window = glfwCreateWindow(500, 500, "LWJGL Triangle", 0, 0);
                if (window == 0) {
                        throw new RuntimeException("Failed to create the GLFW window");
                }
                return window;
        }

        private void setupAndInitializeOpenGLContext() {
                glfwMakeContextCurrent(window);
                glfwSwapInterval(1);
                glfwShowWindow(window);
                GL.createCapabilities();
        }

        private boolean gCanBeChanged() {
                return true;
        }

        static class Context{
                private static float g;

                public Context(float g){
                        Context.g = g;
                }

                public float getG() {
                        return g;
                }
        }
}
