package com.fish.feelit.gameobj;

import com.fish.feelit.gameobj.phyobj.Particle;
import org.joml.Vector2d;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL11;

public class Camera2d extends AbstractGameObject{
        private float rotation;
        private float zoom;
        private Vector2d position;

        public Camera2d(String name, double x, double y, double vx, double vy , float rotation,float zoom) {
                super(name,x,y,vx,vy);
                this.rotation = rotation;
                this.zoom = zoom;
                this.position = new Vector2d(x,y);
        }

        public void move(float dt) {
                position.x += vx*dt;
                position.y += vy*dt;
        }

        public void rotate(float angle) {
                rotation += angle;
        }

        public void zoom(float amount) {
                zoom += amount;
                if (zoom < 0.1f) zoom = 0.1f; //避免过小
        }

        public void apply() {
                // 1. 重置模型视图矩阵
                GL11.glLoadIdentity();

                // 2. 应用摄像机变换（顺序：缩放 → 旋转 → 平移）
                GL11.glScalef(zoom, zoom, 1);
                GL11.glRotatef(rotation, 0, 0, 1);
                GL11.glTranslatef((float) -position.x, (float) -position.y, 0);
        }

        public Vector2d getPosition() {
                return position;
        }

        public void setPosition(double x, double y) {
                this.position = new Vector2d(x,y);
        }

        public float getRotation() {
                return rotation;
        }

        public float getZoom() {
                return zoom;
        }

        public void setZoom (float zoom) {
                this.zoom = zoom;
        }

        public void init(long windowPtr) {
                int[] width = new int[1];
                int[] height = new int[1];
                GLFW.glfwGetWindowSize(windowPtr,width,height);
                GL11.glMatrixMode(GL11.GL_PROJECTION);
                GL11.glLoadIdentity();
                GL11.glOrtho(0,width[0], height[0], 0, -1, 1); //fixme: 800,600传入窗口width,height
                GL11.glMatrixMode(GL11.GL_MODELVIEW);

        }

        /**
         * <h4>应用摄像机变换 drawInit()</h4>
         * ps: 请在渲染any物体前调用
         */
        public void drawInit() {
                this.apply();
        }
}
