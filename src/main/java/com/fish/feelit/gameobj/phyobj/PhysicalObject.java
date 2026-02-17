package com.fish.feelit.gameobj.phyobj;

import com.fish.feelit.gameobj.phyobj.particle.Particle;

/**
 * <h1>物理物体类PhysicalObject</h1>
 */
public class PhysicalObject {
        /**
         * protected字段 String 物体名
         */
        protected String name;
        /**
         * protected字段 double x,y位置
         */
        protected double x,
        /**
         * protected字段 double x,y位置
         */
        y;
        /**
         * protected字段 double 速度vx,vy
         */
        protected double vx,
        /**
         * protected字段 double 速度vx,vy
         */
        vy;
        /**
         * protected字段 double 加速度ax,ay<br>
         * fixme: 这个算石山一部分，本不应存上一帧的加速度用于{@link Particle#drawParticle()}内
         */
        protected double ax,
        /**
         * protected字段 double 加速度ax,ay
         */
        ay;

        /**<h4>物理物体类的构造函数PhysicalObject()}</h4>
         *
         * @param name 实例名{@link  #name}
         * @param x 初位置: ({@link #x},{@link #y})
         * @param y 初位置: ({@link #x},{@link #y})
         * @param vx 初速: ({@link #vx},{@link #vy})
         * @param vy 初速: ({@link #vx},{@link #vy})
         */
        public PhysicalObject(String name, double x, double y, double vx, double vy) {
                this.name = name;
                this.x = x;
                this.y = y;
                this.vx = vx;
                this.vy = vy;
                this.ax = 0D;
                this.ay = 0D;
        }

        /**
         * <h4>{@link #name}的getter方法</h4>
         * @return {@link #name}
         */
        public String getName() {
                return name;
        }

        /**
         * <h4>{@link #name}的getter方法(toString()形)</h4>
         * 重写了{@link Object#toString()}方法，作为{@link com.fish.feelit.gameobj.World.AbstractRegistry#register}中使用的{@link #getName()}方法
         * @return
         */
        @Override
        public String toString() {
                return this.getName();
        }
}
