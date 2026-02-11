

import com.fish.feelit.gameobject.phyobj.Particle;
import org.lwjgl.opengl.GL;

import java.util.ArrayList;
import java.util.Vector;

import static java.lang.Math.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;

public class ImmediateModeTest {
    public static final float g = 0.1f;

    static class Particle {
        float x, y;
        float vx,vy;
        float radius;
        float mass;
        float quantity;
        float r,g,b;
        Particle(float x, float y, float vx, float vy,  float radius, float mass, float quantity, float r, float g, float b) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.radius = radius;
            this.mass = mass;
            this.quantity = quantity;
            this.r = r;
            this.g = g;
            this.b = b;
        }

        void draw() {
            glColor3f(r, g, b);
            glPointSize(radius);
            glBegin(GL_POINTS);
            glVertex2f(x, y);
            glEnd();
        }

        void update(float dt) {
            float B = 1f;
            float E = 0.03f;
            float Fx = quantity * vy * B;
            float Fy = quantity * E - quantity * vx * B ;

            float ax = Fx / mass;
            float ay = Fy / mass;

            vx += ax * dt;
            vy += ay * dt;

            x += vx * dt;
            y += vy * dt;
        }
    }

    static void main() {
        long window = init();


//        Particle parA = new Particle(0.0f, 0.0f, 0.1f, 0.0f, 1.0f, 0.2f, 0.3f, 1.0f, 0.0f, 0.0f);
        Particle parB = new Particle(-1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.2f, 0.2f, 0.0f, 1.0f, 0.0f);

        ArrayList<Particle> pars = new ArrayList<Particle>();
//        pars.add(parA);
        pars.add(parB);

        long time = 1;
        while (!glfwWindowShouldClose(window)) {
            glfwPollEvents();
            // ESC退出
            if (glfwGetKey(window, GLFW_KEY_ESCAPE) == GLFW_TRUE) {
                glfwSetWindowShouldClose(window, true);
            }

            glColor3f(0.0f, 0.0f, 0.0f);

            float dt = 0.05f;
            for(Particle par : pars) {
                par.draw();
                par.update(dt);
//                IO.println(par.x + " " + par.y + " " + par.vx + " " + par.vy);
            }

            glfwSwapBuffers(window);
            time++;
        }
    }

    private static void draw(long time) {
        drawSin(time);
    }

    private static void drawSin(long time) {
        glColor3f(1.0f, 1.0f, 1.0f);
        glPointSize(2.0f);
        glBegin(GL_POINTS);
            float x = (float) time * 0.01f;
            float y = (float) ((float) 0.5f * sin(time));
            glVertex2f(x, y);
        glEnd();
    }

    private static long init() {
        initializeGLFW();
        long window = createWindow();
        setupAndInitializeOpenGLContext(window);
        return window;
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

    private static void setupAndInitializeOpenGLContext(long window) {
        glfwMakeContextCurrent(window);
        glfwSwapInterval(1);
        glfwShowWindow(window);
        GL.createCapabilities();
    }
}
