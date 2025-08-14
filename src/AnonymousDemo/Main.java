package AnonymousDemo;

public class Main {
    public static void main(String[] args) {
        MyInterface myInter = new MyInterface() {
            @Override
            public String getName() {
                return "Lithesh";
            }

            @Override
            public String getDesignation() {
                return "Manager";
            }
        };

        System.out.println(myInter.getDesignation());
        System.out.println(myInter.getName());

    }
}
