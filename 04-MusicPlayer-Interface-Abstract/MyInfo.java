public class MyInfo {
    public static void main(String[] args) {
        CDPlayer cd1 = new CDPlayer();
        cd1.brand = "JooJu";
        System.out.println(cd1.connect());
        System.out.println(cd1.info());
        System.out.println(cd1.play());

        Smartphone phone1 = new Smartphone();
        phone1.brand = "Apple";
        System.out.println(phone1.connect());
        System.out.println(phone1.info());
        System.out.println(phone1.play());
    }

}
