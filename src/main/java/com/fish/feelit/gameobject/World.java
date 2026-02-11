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

    public void getCircleVertices(int x0, int y0, int radius) {
        float theta = 0;
        float deltaTheta = (float) (10/ ( PI * 2 ));
        float[] vertices = new float[0];
        while (theta < 2 * PI) {
            float[] triVertices = World.getTriangleVertices(
                    (float) x0,                      (float) y0, // 圆形O
                    (float) cos(theta),              (float) sin(theta),
                    (float) cos(theta + deltaTheta), (float) sin(theta + deltaTheta)
            ); // 长度为9
            int i = 0;
            for (float coordinates : triVertices ) {
                byte len = (byte) (vertices.length);
                vertices[len + i] = triVertices[i];
            }



            theta += deltaTheta;
        }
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




    static void main(String[] args) {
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

            glEnableClientState(GL_VERTEX_ARRAY);
            glVertexPointer(3, GL_FLOAT, 0, vertexBuffer);
            glDrawArrays(GL_TRIANGLES, 0, 3);
            glDisableClientState(GL_VERTEX_ARRAY);

            glfwSwapBuffers(w.getWindow());
        }

        // 释放内存
        memFree(vertexBuffer);
    }
}
