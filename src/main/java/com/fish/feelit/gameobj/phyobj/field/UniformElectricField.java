package com.fish.feelit.gameobj.phyobj.field;

import org.joml.Vector2d;
import org.joml.Vector2f;
import org.joml.Vector3f;

import static java.lang.Math.*;

/**
 * <h1>匀强电场类 UniformElectricField</h1>
 */
public class UniformElectricField extends AbstractField {
        /**
         * private字段 Vec3f 电场强度/电场场量/电场场矢量
         */
        private Vector2d eFieldVec;

        /**
         * <h4>构造函数</h4>
         *
         * @param name 实例名{@link  #name}
         * @param vecX 场矢(vecX, vecY)
         * @param vecY 场矢(vecX, vecY)
         */
        public UniformElectricField(String name, double vecX, double vecY) {
                super(name);
                this.eFieldVec = new Vector2d(vecX, vecY);
        }

        /**
         * <h4>构造函数</h4>
         * @param name 实例名{@link  #name}
         * @param E 场强大小
         * @param theta 场强方向
         */
        public UniformElectricField(String name, float E, int thetaDegree) {
                super(name);
                this.eFieldVec = new Vector2d(
                        E* Math.cos(PI*thetaDegree/90),
                        E* Math.sin(PI*thetaDegree/90)
                );
        }

        /**
         * <h4>字段{@link #eFieldVec}的getter方法</h4>
         * @return {@link #eFieldVec}
         */
        public Vector2d getEFieldVec() {
                return eFieldVec;
        }
}
