package com.fish.feelit.gameobj.phyobj.field;

import com.fish.feelit.gameobj.phyobj.PhysicalObject;
import com.fish.feelit.gameobj.phyobj.particle.Particle;

/**
 * <h1>场抽象类 AbstractField</h1>
 */
public abstract class AbstractField extends PhysicalObject {
        /**
         * <h4>构造函数</h4>
         *
         * @param name 实例名{@link  #name}
         */
        public AbstractField(String name) {
                super(name, 0, 0, 0,0);
        }
}
