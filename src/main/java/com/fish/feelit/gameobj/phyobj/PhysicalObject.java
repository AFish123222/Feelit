package com.fish.feelit.gameobj.phyobj;

/**
 * <h1>物理物体类PhysicalObject</h1>
 */
public class PhysicalObject {
        protected String name;
        protected double x, y;
        protected double vx, vy;
        protected double ax,ay;

        /**<h4>物理物体类的构造函数PhysicalObject()}</h4>
         *
         * @param name 实例名
         * @param x 初位置: (x,y)
         * @param y 初位置: (x,y)
         * @param vx 初速: vec(vx,vy)
         * @param vy 初速: vec(vx,xy)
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
}
