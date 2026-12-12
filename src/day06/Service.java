package day06;

public class Service {
    private String name;
    private int durationDays;
    private double fee;

    public Service(String name, int durationDays, double fee){
        setName(name);
        setDurationDays(durationDays);
        setFee(fee);
    }

    private void setName(String name) {
        if (name.isBlank() || name.isEmpty()){
            throw new IllegalArgumentException("Название не должно быть пустым");
        }
        this.name = name;
    }

    private void setDurationDays(int durationDays) {
        if (durationDays <= 0) {
            throw new IllegalArgumentException("Срок должен быть больше нуля");
        }
        this.durationDays = durationDays;
    }

    private void setFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Госпошлина не должна быть меньше нуля");
        }
        this.fee = fee;
    }

    private String getName () {
        return name;
    }

    private int getDurationDays () {
        return durationDays;
    }

    private double getFee () {
        return fee;
    }

    public String getInfo() {
        return name + ": " + durationDays + " дн. , пошлина " + fee;
    }
}
