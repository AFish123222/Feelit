package com.fish.feelit.gameobj;

public class AbstractGameObject {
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

        public AbstractGameObject(String name, double x, double y, double vx, double vy) {
                this.name = name;
                this.x = x;
                this.y = y;
                this.vx = vx;
                this.vy = vy;
        }
}
