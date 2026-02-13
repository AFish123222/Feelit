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
                super(name,x, y, vx, vy);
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
                double B = 1D;
                double E = 0.03D;
                class Fuctions{
                        double ax(double vy_last) {
                                double Fx = quantity * vy_last * B;
                                return Fx / mass;
                        }
                        double ay(double vx_last) {
                                double Fy = quantity * E - quantity * vx_last * B;
                                return Fy / mass;
                        }
                        double vx(double vxlast, double axlast) {
                                return vxlast + axlast * dt;
                        }
                        double vy(double vylast, double aylast) {
                                return vylast + aylast * dt;
                        }
                }
//                // 合成力
//                // TODO: 改用自造的vec2d
//                double Fx = quantity * vy * B;
//                double Fy = quantity * E - quantity * vx * B ;
//
//                double ax0 = ax;
//                double ay0 = ay;
//                // 牛二
//                double ax1 = Fx / mass;
//                double ay1 = Fy / mass;
//
//                double vx0 = vx;
//                double vy0 = vy;
//
//                double x0 = x;
//                double y0 = y;

                class Integral {//积分法集锦
                        // 矩形积分
                        double rectangleIntegral(double F0, double f1, double dx) {
                                double F1 = F0 + f1 * dx;
                                return F1;
                        }

                        // 梯形积分
                        double trapezoidalIntegral(double F0,double f0, double f1, double dx) {
                                double F1 = F0 + (f0+f1) * dx * 0.5D;
                                return F1;
                        }

                        // RK4四阶龙格-库塔方法
//                        double rk4(double F0, double f0, double dx) {
//                                double F1 = F0 + f0 * dx;
//                                double F2 = F1 + f1
//                                return null;
//                        }
                }

                // 步进(积分)
                //矩形近似积分(欧拉法)
//                double vx1 = vx0 + ax0 * dt; //dv = a·dt
//                double vy1 = vy0 + ay0 * dt;
//                double x1 = x0 + vx0 * dt; //dx = v·dt
//                double y1 = y0 + vy0 * dt;
//                double axr = ax1;
//                double ayr = ay1;
//                double vxr = vx1;
//                double vyr = vy1;
//                double xr = x1;
//                double yr = y1;
//                //梯形近似积分 //没用
//                double vx1 = vx0 + (ax0 + ax1) * dt * 0.5D; //dv = a·dt
//                double vy1 = vy0 + (ay0 + ay1) * dt * 0.5D;
//                double x1  = x0  + (vx0 + vx1) * dt * 0.5D; //dx = v·dt
//                double y1  = y0 +  (vy0 + vy1) * dt * 0.5D;
        // RK4四阶龙格-库塔方法
        // ???
                Fuctions f = new Fuctions();
            // dv = a·dt
                double vx0 = vx;
                        double vy0 = vy;
                double ax0 = f.ax(vy0);
                        double ay0 = f.ay(vx0);
                double kvx1 = ax0 ;
                        double kvy1 = ay0;
                double kvx2 = (quantity * (vy0 + kvy1*(dt*0.5D)) * B)/mass;
                        double kvy2 = (quantity * E - quantity * (vx0 + kvx1*(dt*0.5D)) * B)/mass;
                double kvx3 = (quantity * (vy0 + kvy2*(dt*0.5D) ) * B)/mass;
                        double kvy3 = (quantity * E - quantity * (vx0 + kvx2*(dt*0.5D) ) * B)/mass;
                double kvx4 = (quantity * (vy0 + kvy3*dt) * B)/mass;
                        double kvy4 = (quantity * E - quantity * (vx0 + kvx3*dt) * B)/mass;
                double axr = (kvx1 + 2*kvx2 + 2*kvx3 + kvx4)/6;
                        double ayr = (kvy1 + 2*kvy2 + 2*kvy3 + kvy4)/6;
                double vxr = vx0 + axr*dt;
                        double vyr = vy0 + ayr*dt;
            // dx = v·dt
                double x0 = x;
                        double y0 = y;
                double Vx = vxr;
                        double Vy = vyr;
                double kx1 = Vx;
                        double ky1 = Vy;
                double kx2 = x0 + kx1*(dt*0.5D);
                        double ky2 = y0 + ky1*(dt*0.5F);
                double kx3 = x0 + kx2*(dt*0.5D);
                        double ky3 = y0 + ky2*(dt*0.5D);
                double kx4 = x0 + kx3*dt;
                        double ky4 = y0 + ky3*dt;
                double xr = x0 + (kx1 + 2*kx2 + 2*kx3 + kx4)*dt;
                        double yr = y0 + (ky1 + 2*ky2 + 2*ky3 + ky4)*dt;

        //更新字段
                ax = axr;//r->result
                ay = ayr;
                vx = vxr;
                vy = vyr;
                x  = xr;
                y  = yr;
        }
}
