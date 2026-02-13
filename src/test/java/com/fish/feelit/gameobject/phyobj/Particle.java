package com.fish.feelit.gameobject.phyobj;

import com.fish.feelit.gameobject.World;
@Deprecated
public class Particle extends PhysicalObject {
    private String name;

    private float mass;
    private float quantity;

    private float x;
    private float y;
    private float vx;
    private float vy;

    public Particle(String name, float mass, float quantity,  float x, float y, float vx, float vy) {
        this.name = name;
        this.mass = mass;
        this.quantity = quantity;
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
    }

    public String getName() {
        return name;
    }

    public float getMass() {
        return mass;
    }

    public float getQuantity() {
        return quantity;
    }

//    public void setup(ElectricField resultantEField, float dt) {
//        // 受力分析
//        float Fx = this.quantity * resultantEField.getEx();
//        float Fy = this.quantity * resultantEField.getEy();
//        // 牛二
//        float ax = Fx / this.mass;
//        float ay = Fy / this.mass;
//        // 运动步进
//        this.vx = ax * dt;
//        this.vy = ay * dt;
//        this.x += this.vx * dt;
//        this.y += this.vy * dt;
//    }

    static void main() {
        World world = new World();


    }

}
