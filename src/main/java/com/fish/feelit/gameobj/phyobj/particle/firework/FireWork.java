package com.fish.feelit.gameobj.phyobj.particle.firework;

import com.fish.feelit.gameobj.phyobj.field.UniformElectricField;
import com.fish.feelit.gameobj.phyobj.particle.Particle;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;

import static java.lang.Math.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL11.glEnd;
import static org.lwjgl.opengl.GL11.glVertex2f;

public class FireWork extends Particle {
        private float boomHeight = 6;

        /**
         * <h5>Firework烟花类的构造函数Particle()</h5>
         * {@inheritDoc}
         *
         * @param name
         * @param x        初始位置(x,y)
         * @param y        初始位置(x,y)
         * @param vx       初速vec(vx,vy)
         * @param vy       初速vec(vx,vy)
         * @param radius   粒子半径，在{@link Particle#drawParticle()}中传入{@link GL11#glPointSize(float radius)}
         * @param mass     质量m，在{@link Particle#update(double dt)}参与牛二等
         * @param quantity 电荷量q,在{@link Particle#update(double dt)}参与洛伦兹力qvB、电场力qE等
         * @param r        颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         * @param g        颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         * @param b        颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         */
        public FireWork(String name, double x, double y, double vx, double vy, float radius, double mass, double quantity,float r, float g, float b, int tailLength) {
                super(name, x, y, vx, vy, radius, mass, 0, r, g, b,tailLength);
        }

        public ArrayList<Particle> update(double dt, ArrayList<Particle> particles, ArrayList<UniformElectricField> uniformElectricFields) {//起爆高度
//                logger.printParamValue("y",y );
                boomHeight = 8f;
                if (y < boomHeight) {
                        particles =  super.update(dt,particles,uniformElectricFields);
                }
                else {


//                        logger.info("OK");
                        for (int i=0; i<100; i++) {
                                double fireV = random();
                                float theta = (float) ((double) i *2*PI/100);
                                double fireVx = fireV * cos(theta);
                                double fireVy = fireV * sin(theta);
                                particles.add(new Particle(
                                        name + "'s Fire"+ i,
                                        x,y,
                                        fireVx, fireVy,
                                        radius/2,
                                        mass/4,
                                        (double) 0,
                                        (float) random(), (float) random(), (float) random(),
                                        20
                                ));
                                particles.getLast().setShowVelocity(false);
                                particles.remove(this);
                        }

                }
                return particles;
        }

        @Override
        public void drawParticle() {
                super.drawParticle();
                glColor3f(1.0f, 1.0f, 1.0f);
                glBegin(GL_LINES);
                        glVertex2f(-10f,boomHeight);
                        glVertex2f(10f,boomHeight);
                glEnd();
        }

}
