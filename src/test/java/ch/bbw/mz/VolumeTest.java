package ch.bbw.mz;

public class VolumeTest {
    public static void main(String[] args) {
        Volume volume = new Volume(2, 3, 4);
        System.out.println("Cuboid Volume: " + volume.calculatecuboidVolume());
        volume.setWidth(5);
        System.out.println("Cylinder Volume: " + volume.calculatecylinderVolume());
    }
}
