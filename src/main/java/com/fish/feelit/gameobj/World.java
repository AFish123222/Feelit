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
        /**
         * private字段 long 窗口指针
         */
        private final long window;

        /**
         * private字段 WorldContext 世界上下文
         */
        private WorldContext worldContext;

        /**
         * <h4>World的构造方法</h4>
         * ---<br>
         * 初始化GLFW、创建窗口、初始化gl上下文、绑定了窗口大小调整的Callback函数
         */
        public World(){
                initializeGLFW();
                this.window = createWindow();
                setupAndInitializeOpenGLContext();
                setFramebufferSizeCallback();
        }

        /**
         * <h4>世界上下文字段{@link #worldContext}的getter方法</h4>
         * @return 世界上下文字段{@link #worldContext}
         */
        public WorldContext getWorldContext() {
                return worldContext;
        }

        /**
         * <h4>世界上下文字段{@link #worldContext}的setter方法</h4>
         * @param worldContext 新的世界上下文
         */
        public void setWorldContext(WorldContext worldContext) {
                this.worldContext = worldContext;
        }

        /**
         * <h4>窗口指针{@link #window}的getter()方法</h4>
         * @return 窗口指针{@link #window}
         */
        public long getWindow() {
                return window;
        }

        /**
         * <h4>注册视口大小自动调整窗口回调函数setFramebufferSizeCallback()</h4>
         */
        private void setFramebufferSizeCallback() {
                glfwSetFramebufferSizeCallback(
                        window,
                        (window, width, height) ->
                                glViewport(0, 0, width, height)
                );
        }

        /**
         * <h4>glfw初始化函数initializeGLFW()</h4>
         */
        private static void initializeGLFW() {
                if (!glfwInit()) {
                        throw new IllegalStateException(
                                "Unable to initialize GLFW"
                        );
                }

                glfwDefaultWindowHints();
                glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
                glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        }

        /** <h4>窗口创建函数createWindow()</h4>
         * 在构造函数中，其返回值已存入{@link #window}
         * @return 窗口指针
         */
        private long createWindow() {
                long window = glfwCreateWindow(500, 500, "LWJGL Triangle", 0, 0);
                if (window == 0) {
                        throw new RuntimeException("Failed to create the GLFW window");
                }
                return window;
        }

        /** <h4>创建&绑定OpenGL上下文函数setupAndInitializeOpenGLContext()</h4>
         *
         */
        private void setupAndInitializeOpenGLContext() {
                glfwMakeContextCurrent(window);
                glfwSwapInterval(1);
                glfwShowWindow(window);
                GL.createCapabilities();
        }



        /**
         * <h1>世界上下文类WorldContext</h1>
         */
        public static class WorldContext {
                /**
                 * private float 重力加速度 <br>
                 * getter:{@link #getG()} <br>
                 * setter:{@link #setG(float)} <br>
                 */
                private static float g;

                /** <h1>构造函数WorldContext()</h1>
                 */
                public WorldContext(){
                        WorldContext.g = 10f;
                }

                /** <h4>字段{@link #g}的getter方法</h4>
                 * @return 字段{@link #g}值
                 */
                public float getG() {
                        return g;
                }

                /** <h4>字段{@link #g}的setter方法</h4>
                 * 仅当{@link #g}可改变({@link #gCanBeChanged()} == true)时修改{@link #g}
                 * @param gValue
                 */
                public void setG(float gValue) {
                        if(gCanBeChanged()) {
                                g = gValue;
                        }
                }

                private boolean gCanBeChanged() {
                        return true;
                }
        }
}
