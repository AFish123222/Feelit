package com.fish.feelit.gameobj.phyobj;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL11.GL_POINTS;
import static org.lwjgl.opengl.GL11.glEnd;
import static org.lwjgl.opengl.GL11.glVertex2f;

/**
 * <h1>粒子类</h1>(相较于{@link Ball}不受重力)</br>
 * <p>
 * 父类：物理物体{@link PhysicalObject}
 */
public class Particle extends PhysicalObject {
       private float radius;
       private double mass;
       private double quantity; //电荷量q
       private float r,g,b; //粒子颜色

        /** <h5>Particle粒子类的构造函数{@link #Particle(String, float, float, float, float, float, float, float, float, float, float)}</h5>
         * {@inheritDoc}
         * @param x 初始位置(x,y)
         * @param y 初始位置(x,y)
         * @param vx 初速vec(vx,vy)
         * @param vy 初速vec(vx,vy)
         * @param radius 粒子半径，在{@link Particle#draw()}中传入{@link org.lwjgl.opengl.GL11#glPointSize(float radius)}
         * @param mass 质量m，在{@link Particle#update(float dt)}参与牛二等
         * @param quantity 电荷量q,在{@link Particle#update(float dt)}参与洛伦兹力qvB、电场力qE等
         * @param r 颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         * @param g 颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         * @param b 颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         */
        public Particle(String name, double x, double y, double vx, double vy, float radius, double mass, double quantity, float r, float g, float b) {
                super(name,x, y, vx, vy);
                this.radius = radius;
                this.mass = mass;
                this.quantity = quantity;
                this.r = r;
                this.g = g;
                this.b = b;
        }

        /** <h4>绘制方法draw()</h4>
         * 请在渲染循环中，更新({@link #update(float)})后调用
         */
        public void draw() {
                glColor3f(r, g, b);
                glPointSize(radius);
                glBegin(GL_POINTS);
                glVertex2f((float) x, (float) y);
                glEnd();
        }

        /** <h4>更新方法update()</h4>
         *  tick中，计算受力，更新粒子速度、位置</br>
         *  <p>
         *  请在渲染循环中{@link #draw()}前调用
         *
         * @param dt 传入时间间隔
         */
        public void update(double dt) {
                double B = 1D;
                double E = 0.03D;
                // 合成力
                // TODO: 改用自造的vec2d
                double Fx = quantity * vy * B;
                double Fy = quantity * E - quantity * vx * B ;

                // 牛二
                double ax = Fx / mass;
                double ay = Fy / mass;

                // 步进(积分)
                /*
                    此处可理解为矩形近似积分法，dS += f*dx
                 */
                vx += ax * dt;
                vy += ay * dt;
                x  += vx * dt;
                y  += vy * dt;
        }
}
