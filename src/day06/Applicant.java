package day06;

public class Applicant {
    private String fullName;
    private String inn;
    private String phone;

    public Applicant(String fullName, String inn, String phone) {   // ← конструктор
        setFullName(fullName);
        setInn(inn);
        setPhone(phone);
    }

    public String getInfo() {
        String data = fullName + ", " + "ИНН " + inn + ", " + "тел. " + phone;
        return data;
    }

    public String getFullName() {
        return fullName;
    }

    public String getInn() {
        return inn;
    }

    public String getPhone() {
        return phone;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("ФИО не может быть пустым");
        }
        this.fullName = fullName;
    }

    public void setInn(String inn) {
        if (inn == null || inn.length() != 9) {
            throw new IllegalArgumentException("ИНН должен состоять из 9 символов");
        }
        for (int i = 0; i < inn.length(); i++) {
            if (!Character.isDigit(inn.charAt(i))) {
                throw new IllegalArgumentException("ИНН должен состоять из цифр");
            }
        }
        this.inn = inn;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.startsWith("+992") || phone.length() != 13) {
            throw new IllegalArgumentException("Телефон должен быть в формате +992XXXXXXXXX");
        }
        this.phone = phone;
    }
}
