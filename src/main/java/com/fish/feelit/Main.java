package com.fish.feelit;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    static void main() throws InterruptedException {
        PhysicalObject[] phyObjs = new PhysicalObject[0];
        // Ball obj = Ball(String name, float mass, float quantity)
        Particle particleA = Particle("A",10f , 1f);
        phyObjs[0] = particleA;

        ElectricField[] eFields = new ElectricField[0];
//        UniformElectricField eFieldA = UniformElectricField(String name,vec fieldVector);
        UniformElectricField eFieldA = UniformElectricField("Ea",2.0f,45*DEGEREE);
        eFields[0] = eFieldA;
        ElectricField resultantElectricField = ElectricField.getElectricField().Summarize(eFieldA);

        World world2d =  World.init(WORLD2d);

        // Main Cycle
        while (!window.shouldClosed()) {
            for(PhysicalObject phyObj : phyObjs) {
                phyObj.setup();
                phyObj.draw();
            }
            Thread.sleep(10);
        }

        world2d.close();
    }
}
