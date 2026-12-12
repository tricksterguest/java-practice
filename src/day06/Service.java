package day06;

public class Service {
    private String name;
    private int durationDays;
    private double fee;

    public Service(String name, int durationDays, double fee) {
        setName(name);
        setDurationDays(durationDays);
        setFee(fee);
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название не должно быть пустым");
        }
        this.name = name;
    }

    public void setDurationDays(int durationDays) {
        if (durationDays <= 0) {
            throw new IllegalArgumentException("Срок должен быть больше нуля");
        }
        this.durationDays = durationDays;
    }

    public void setFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Госпошлина не должна быть меньше нуля");
        }
        this.fee = fee;
    }

    public String getName() {
        return name;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public double getFee() {
        return fee;
    }

    public String getInfo() {
        return name + ": " + durationDays + " дн., пошлина " + String.format("%.2f", fee);
    }
}
