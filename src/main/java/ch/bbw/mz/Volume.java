package ch.bbw.mz;

/**
 * Volume calculations for different shapes.
 * 
 * Converted from Lombok to explicit methods to avoid annotation-processor
 * incompatibilities with newer JDKs in the build environment.
 *
 * @author Mike Zogheib
 */
public class Volume {
    private double length;
    private double width;
    private double height;

    // No-arg constructor
    public Volume() {
    }

    // All-args constructor
    public Volume(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    // Getters and setters
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double calculatecylinderVolume() {
        return Math.PI * Math.pow(width / 2, 2) * height;
    }

    public double calculatecuboidVolume() {
        return length * width * height;
    }
}
