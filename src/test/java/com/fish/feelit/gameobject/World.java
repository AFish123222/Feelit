package com.fish.feelit.gameobject;

import org.lwjgl.opengl.GL;

import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static java.lang.Math.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.*;
@Deprecated
public class World {
    private long window;

    public World() {
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_TRUE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);

        createWindow();
        setupAndInitializeOpenGLContext();
    }

    public long getWindow() {
        return window;
    }

    public static float[] getTriangleVertices(float p1x, float p1y, float p2x, float p2y, float p3x, float p3y) {
        return new float[]{
                p1x, p1y, 0.0f,
                p2x, p2y, 0.0f,
                p3x, p3y, 0.0f
        };
    }

    public void drawCircle(float x0, float y0, float radius) {
        glColor3f(1.0f, 1.0f, 1.0f);
        glBegin(GL_TRIANGLE_FAN);
        glVertex2f(0.0f, 0.0f);
        for (int i = 0; i <= 50; i++) {
            float angle = (float) (2.0f * PI * i / 50);
            float x = (float) (cos(angle) * radius + x0);
            float y = (float) (sin(angle) * radius + y0);
            glVertex2f(x, y);
        }
        glEnd();
    }

    private void createWindow() {
        window = glfwCreateWindow(500, 500, "Feelit", 0, 0);
        if (window == 0) {
            throw new RuntimeException("Failed to create the GLFW window");
        }
    }

    private void setupAndInitializeOpenGLContext() {
        glfwMakeContextCurrent(window);
        glfwSwapInterval(1);
        glfwShowWindow(window);
        GL.createCapabilities();
    }




    static void main(String[] args) throws InterruptedException {
        World w = new World();

        float[] vertices = w.getTriangleVertices(
                0.0f, 0.5f,
                -0.5f, -0.5f,
                0.5f, -0.5f
        );


        FloatBuffer vertexBuffer = memAllocFloat(vertices.length);
        vertexBuffer.put(vertices).flip();

        while (!glfwWindowShouldClose(w.getWindow())) {
            glfwPollEvents();
            glClear(GL_COLOR_BUFFER_BIT);

            glColor3f(0.0f, 1.0f, 0.0f);

//            glEnableClientState(GL_VERTEX_ARRAY);
//            glVertexPointer(3, GL_FLOAT, 0, vertexBuffer);
//            glDrawArrays(GL_TRIANGLES, 0, 3);
//            glDisableClientState(GL_VERTEX_ARRAY);
            w.drawCircle(0.4f, 0.6f, 0.1f);

            glfwSwapBuffers(w.getWindow());
        }

        // 释放内存
        memFree(vertexBuffer);
    }
}
