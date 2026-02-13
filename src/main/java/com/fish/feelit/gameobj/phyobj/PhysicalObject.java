package com.fish.feelit.gameobj.phyobj;

/**
 * <h1>物理物体类PhysicalObject</h1>
 */
public class PhysicalObject {
        protected String name;
        protected float x, y;
        protected float vx, vy;

        /**<h5>物理物体类的构造函数{@link #PhysicalObject(String, float, float, float, float)}</h5>
         *
         * @param name 实例名
         * @param x 初位置: (x,y)
         * @param y 初位置: (x,y)
         * @param vx 初速: vec(vx,vy)
         * @param vy 初速: vec(vx,xy)
         */
        public PhysicalObject(String name, float x, float y, float vx, float vy) {
                this.name = name;
                this.x = x;
                this.y = y;
                this.vx = vx;
                this.vy = vy;
        }
}
