// TODO: 完善JavaDoc注释
// TODO: 1.命令行生成phyobj对象，更改物理量 --> 2.外部脚本（批处理指令）生成
// TODO: 将场类实例推入数组，存储在world.context对象供PhyObj.setup使用

// TODO:写UI
//          Q1: 另开窗口，线程通讯 or opengl立即模式写UI&动画



import com.fish.feelit.gameobject.phyobj.PhysicalObject;
import org.lwjgl.opengl.GL;

import java.util.ArrayList;

import static java.lang.Math.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;

public class ImmediateModeTest {
    static void main() {
        World world =  new World();
        long window = world.getWindow();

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

    @Deprecated
    private static long init() throws Exception {
        /**
         * World world =  new World();
         *         long window = world.getWindow();
         */
//        initializeGLFW();
//        long window = createWindow();
//        setupAndInitializeOpenGLContext(window);
//        return window;
          throw new HasBeenGivenUpException("ImmediateModeTest.init()");
    }

    static class HasBeenGivenUpException extends Exception {
        /**
        * （类、方法 etc.）已弃用自定义异常类
        **/
        public HasBeenGivenUpException(String message) {
            super(message);
        }
    }

    static class World {
        /**
         * 世界对象
         * 持有：窗口指针 || 基本物理
         * **/
        private final long window;

        public static float g = 0.1f;

        private Context context;

        public World(){
            initializeGLFW();
            this.window = createWindow();
            setupAndInitializeOpenGLContext(this.window);
        }

        public void setG(float gValue) {
            if(gCanBeChanged()) {
                g = gValue;
            }
        }

        public void getContext(Context context){
            this.context = context;
        }

        public long getWindow() {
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

        private boolean gCanBeChanged() {
            return true;
        }

            public Context getContext() {
                    return context;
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

    static class PhysicalObject {
        float x, y;
        float vx, vy;
        PhysicalObject(float x, float y, float vx, float vy) {}

    }

    static class Ball extends PhysicalObject {
        Ball(float x, float y, float vx, float vy) {
            super(x, y, vx, vy);
        }
    }

    static class Particle extends PhysicalObject {
        float radius;
        float mass;
        float quantity; //电荷量q
        float r,g,b; //粒子颜色
        Particle(float x, float y, float vx, float vy,  float radius, float mass, float quantity, float r, float g, float b) {
            super(x, y, vx, vy);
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
}
