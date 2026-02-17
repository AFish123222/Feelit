package com.fish.feelit.gameobj.phyobj.particle;

import com.fish.feelit.gameobj.phyobj.Ball;
import com.fish.feelit.gameobj.phyobj.PhysicalObject;
import com.fish.feelit.gameobj.phyobj.field.UniformElectricField;
import com.fish.feelit.gameobj.phyobj.particle.firework.FireWork;
import com.fish.feelit.util.log.Logger;
import org.joml.Vector2d;
import org.joml.Vector2f;
import org.joml.Vector3d;

import java.util.ArrayList;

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
        protected float radius;
        protected double mass;
        protected double quantity; //电荷量q
        protected float r, g, b; //粒子颜色
        /**
         * private字段 Arraylist{Vector2d} 轨迹<br>
         * 在{@link #update(double)}中被塞入<br>
         * 在{@link #drawTrace()}中读取
         */
        protected ArrayList<Vector2d> trace =  new ArrayList<>();
        protected Logger logger = new Logger();
        protected Boolean showVelocity = true;
        protected int tailLength = 100;

        /** <h5>Particle粒子类的构造函数Particle()</h5>
         * {@inheritDoc}
         * @param x 初始位置(x,y)
         * @param y 初始位置(x,y)
         * @param vx 初速vec(vx,vy)
         * @param vy 初速vec(vx,vy)
         * @param radius 粒子半径，在{@link Particle#drawParticle()}中传入{@link org.lwjgl.opengl.GL11#glPointSize(float radius)}
         * @param mass 质量m，在{@link Particle#update(double dt)}参与牛二等
         * @param quantity 电荷量q,在{@link Particle#update(double dt)}参与洛伦兹力qvB、电场力qE等
         * @param r 颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         * @param g 颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         * @param b 颜色(r,g,b)Color3f, 0->0.0f, 255->1.0f
         */
        public Particle(String name, double x, double y, double vx, double vy, float radius, double mass, double quantity, float r, float g, float b, int tailLength) {
                super(name, x, y, vx, vy);
                this.radius = radius;
                this.mass = mass;
                this.quantity = quantity;
                this.r = r;
                this.g = g;
                this.b = b;
                this.tailLength = tailLength;
        }

        public double getX() {
                return x;
        }

        public double getY() {
                return y;
        }

        /** <h4>绘制方法draw()</h4>
         * 请在渲染循环中，更新({@link #update(double)})后调用
         */
        public void drawParticle() {
                glColor3f(r, g, b);
                glPointSize(radius);
                glBegin(GL_POINTS);
                        glVertex2f((float) x, (float) y);
                glEnd();
        }

        /**
         * <h4>绘制尾迹darwTrace()</h4>
         * ps: 线性衰减有bug，会在一定的范围内>1，alpha=1.0f<br>
         * ps: 算法未优化
         */
        public void drawTrace() {
                if (trace.isEmpty()) return;
                float minAlpha = 0f;

                // 1. 计算实际拖尾范围（最多100个点）
                int startIdx = Math.max(0, trace.size() - tailLength);
                int actualTailLength = trace.size() - startIdx;

                // 2. 仅绘制最后100个点（包括小球）
                for (int i = startIdx; i < trace.size(); i++) {
                        // 计算在拖尾范围内的偏移（0表示小球，1表示倒数第二个点，...，99表示第100个点）
                        int offset = trace.size() - 1 - i; // 0~99

                        // fixme: ，我们需要打一开始就衰减，但会在一定的近处内>1，alpha=1.0f
                        // 3. 计算透明度（线性衰减：小球=1.0，第100个点=0.05）
                        float rate;
                        if (actualTailLength == 1) {
                                rate = 1.0f; // 轨迹长度<100时，只有1个点
                        } else {
                                // 线性衰减公式：offset从0到99，rate从1.0降到minAlpha
                                rate = 1.0f - (offset / (float)(actualTailLength - 1)) * (1.0f - minAlpha);
                        }

                        // 4. 确保rate在[0.05, 1.0]范围内
                        rate = Math.max(minAlpha, Math.min(1.0f, rate));

                        // 5. 计算点大小（尖尖效果：起点大，终点小）
//                        float pointSize = radius * rate;

                        // 6. 设置颜色（使用配置的traceColor）
                        glColor4f(r, g, b, rate); // todo:tr,tg,tb加入config
//                        glPointSize(pointSize);

                        // 7. 绘制单点
                        glBegin(GL_POINTS);
                                glVertex2f((float) trace.get(i).x, (float) trace.get(i).y);
                        glEnd();
                }
        }

        public void drawVelocity() {
                if (canShowVelocity()){
                        double Lx = x;
                        double Ly = y;
                        Lx = x + vx;
                        Ly = y + vy;
                        float t =0.1f;
                        glColor3f(r, g, b+1f);
                        glPointSize(1);
                        glBegin(GL_LINE_LOOP);
                        glVertex2f((float) x, (float) y);
                        glVertex2f((float) Lx, (float) Ly);
                        glEnd();
                        glPointSize(5);
                        glBegin(GL_POINTS);
                        glVertex2f((float) Lx, (float) Ly);
                        glEnd();
                }
        }

        protected Boolean canShowVelocity() {
                return showVelocity;
        }

        /** <h4>更新方法update()</h4>
         *  tick中，计算受力，更新粒子速度、位置(RK4方法)</br>
         *  <p>
         *  请在渲染循环中{@link #drawParticle()}前调用
         *
         * @param dt 传入时间间隔
         * @param particles 子类{@link FireWork}覆写需要
         */
        public ArrayList<Particle> update(double dt, ArrayList<Particle> particles, ArrayList<UniformElectricField> uniformElectricFields) {
                double Bz = 0.1; // 磁场强度 (z方向，改为double)
                double q = quantity;

                // 遍历累加得到合场强
                Vector2d sumE = new Vector2d();
                for (UniformElectricField uniformElectricField : uniformElectricFields) {
                        sumE.add(uniformElectricField.getEFieldVec());
                }

                // 修正1: 磁场叉乘方向 (v × B) = (vy*Bz, -vx*Bz)
                // 原代码错误: (-Bz*vy, Bz*vx) -> 应为 (Bz*vy, -Bz*vx)
                // 但RK4中不需要提前计算F，直接使用Fuctions类

                // 定义RK4的加速度计算函数
                class Fuctions {
                        double ax(double vx, double vy) {
                                return (q * (sumE.x + Bz * vy)) / mass; // Fx = q*(Ex + vy*Bz)
                        }
                        double ay(double vx, double vy) {
                                return (q * (sumE.y - Bz * vx)) / mass; // Fy = q*(Ey - vx*Bz)
                        }
                }
                Fuctions f = new Fuctions();

                // RK4四阶龙格-库塔方法
                double vx0 = vx; // 初始速度 (x)
                double vy0 = vy; // 初始速度 (y)

                // 计算k1 (初始时刻)
                double kvx1 = f.ax(vx0, vy0);
                double kvy1 = f.ay(vx0, vy0);

                // 计算k2 (半步后)
                double vx1 = vx0 + kvx1 * dt * 0.5;
                double vy1 = vy0 + kvy1 * dt * 0.5;
                double kvx2 = f.ax(vx1, vy1);
                double kvy2 = f.ay(vx1, vy1);

                // 计算k3 (半步后)
                double vx2 = vx0 + kvx2 * dt * 0.5;
                double vy2 = vy0 + kvy2 * dt * 0.5;
                double kvx3 = f.ax(vx2, vy2);
                double kvy3 = f.ay(vx2, vy2);

                // 计算k4 (全步后)
                double vx3 = vx0 + kvx3 * dt;
                double vy3 = vy0 + kvy3 * dt;
                double kvx4 = f.ax(vx3, vy3);
                double kvy4 = f.ay(vx3, vy3);

                // 计算加速度平均值
                double axr = (kvx1 + 2 * kvx2 + 2 * kvx3 + kvx4) / 6;
                double ayr = (kvy1 + 2 * kvy2 + 2 * kvy3 + kvy4) / 6;

                // 更新速度
                double vxr = vx0 + axr * dt;
                double vyr = vy0 + ayr * dt;

                // RK4计算位置 (使用速度的中间值)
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
                vx = vxr;
                vy = vyr;
                x = xr;
                y = yr;

                // 将新位置存入轨迹
                this.trace.add(new Vector2d(x, y));
                return particles;
        }

        public void setShowVelocity(Boolean showVelocity) {
                this.showVelocity = showVelocity;
        }
}