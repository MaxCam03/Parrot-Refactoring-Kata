package parrot;

public abstract class Parrot {

    protected ParrotTypeEnum type;
    protected int numberOfCoconuts;
    protected double voltage;
    protected boolean isNailed;

    public Parrot(ParrotTypeEnum type, int numberOfCoconuts, double voltage, boolean isNailed) {
        this.type = type;
        this.numberOfCoconuts = numberOfCoconuts;
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

    // Convertimos los métodos con switch en firmas abstractas
    public abstract double getSpeed();
    public abstract String getCry();

    protected double getBaseSpeed() { 
        return 12.0; 
    }
    
    protected double getBaseSpeed(double voltage) {
        return Math.min(24.0, voltage * getBaseSpeed());
    }

    protected double getLoadFactor() { 
        return 9.0; 
    }
}