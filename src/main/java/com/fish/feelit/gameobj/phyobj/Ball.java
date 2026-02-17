package com.fish.feelit.gameobj.phyobj;

import com.fish.feelit.gameobj.phyobj.particle.Particle;

/**
 * <h1>球类</h1>(相较于{@link Particle}受重力mg)</br>
 * <p>
 * 父类：物理物体{@link PhysicalObject}
 */
public class Ball extends PhysicalObject {
        /** <h4>构造函数</h4>
         * {@inheritDoc}
         *
         */
        Ball(String name,float x, float y, float vx, float vy) {
                super(name, x, y, vx, vy);
        }
}