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
        private float r, g, b; //粒子颜色

        /** <h5>Particle粒子类的构造函数Particle()</h5>
         * {@inheritDoc}
         * @param x 初始位置(x,y)
         * @param y 初始位置(x,y)
         * @param vx 初速vec(vx,vy)
         * @param vy 初速vec(vx,vy)
         * @param radius 粒子半径，在{@link Particle#draw()}中传入{@link org.lwjgl.opengl.GL11#glPointSize(float radius)}
         * @param mass 质量m，在{@link Particle#update(double dt)}参与牛二等
         * @param quantity 电荷量q,在{@link Particle#update(double dt)}参与洛伦兹力qvB、电场力qE等
         * @param r 颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         * @param g 颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         * @param b 颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         */
        public Particle(String name, double x, double y, double vx, double vy, float radius, double mass, double quantity, float r, float g, float b) {
                super(name, x, y, vx, vy);
                this.radius = radius;
                this.mass = mass;
                this.quantity = quantity;
                this.r = r;
                this.g = g;
                this.b = b;
        }

        /** <h4>绘制方法draw()</h4>
         * 请在渲染循环中，更新({@link #update(double)})后调用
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
                double B = 1D; // 磁场强度 (z方向)
                double E = 0.03D; // 电场强度 (y方向)

                // 速度导数计算 (加速度)
                class Fuctions {
                        double ax(double vy_last) {
                                return quantity * vy_last * B / mass;
                        }
                        double ay(double vx_last) {
                                return (quantity * E - quantity * vx_last * B) / mass;
                        }
                }
                Fuctions f = new Fuctions();
                double vx0 = vx; // 初始速度 (x)
                double vy0 = vy; // 初始速度 (y)

                //RK4
                //dv = a·dt
                double kvx1 = f.ax(vy0);
                        double kvy1 = f.ay(vx0);
                double kvx2 = f.ax(vy0 + kvy1 * dt * 0.5);
                        double kvy2 = f.ay(vx0 + kvx1 * dt * 0.5);
                double kvx3 = f.ax(vy0 + kvy2 * dt * 0.5);
                        double kvy3 = f.ay(vx0 + kvx2 * dt * 0.5);
                double kvx4 = f.ax(vy0 + kvy3 * dt);
                        double kvy4 = f.ay(vx0 + kvx3 * dt);
                double axr = (kvx1 + 2 * kvx2 + 2 * kvx3 + kvx4) / 6;
                        double ayr = (kvy1 + 2 * kvy2 + 2 * kvy3 + kvy4) / 6;
                // 更新速度 (RK4)
                double vxr = vx0 + axr * dt;
                        double vyr = vy0 + ayr * dt;
                // RK4计算位置 (使用初始速度和加速度中间值)
                double kx1 = vx0;
                        double ky1 = vy0;
                double kx2 = vx0 + kvx1 * dt * 0.5;
                        double ky2 = vy0 + kvy1 * dt * 0.5;
                double kx3 = vx0 + kvx2 * dt * 0.5;
                        double ky3 = vy0 + kvy2 * dt * 0.5;
                double kx4 = vx0 + kvx3 * dt;
                        double ky4 = vy0 + kvy3 * dt;
                double xr = x + (kx1 + 2 * kx2 + 2 * kx3 + kx4) * dt / 6;
                        double yr = y + (ky1 + 2 * ky2 + 2 * ky3 + ky4) * dt / 6;
                // 更新状态
                ax = axr;
                        ay = ayr;
                vx = vxr;
                        vy = vyr;
                x = xr;
                        y = yr;
        }
}