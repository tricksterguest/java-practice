package day06;

public class Day06Demo {
    public static void main(String[] args) {
        Applicant user1 = new Applicant("Иванов", "123456789", "+992907123456");
        System.out.println(user1.getInfo());

        Applicant user2 = new Applicant("Иванова", "123456789", "+992907123456");
        System.out.println(user2.getInfo());

        Service service1 = new Service("Лицензия", 3, 20.50);
        System.out.println(service1.getInfo());

        Service service2 = new Service("Справка", 1, 0.00);
        System.out.println(service2.getInfo());

        Application app1 = new Application(1052, user1, service1);
        System.out.println(app1.getInfo());

        Application app2 = new Application(1053, user2, service1);
        System.out.println(app2.getInfo());

        user1.setFullName("Изменено имя");
        System.out.println(app1.getInfo());

//        Application bad = new Application(1054, null, service1);
//        System.out.println(bad.getInfo());
    }
}
