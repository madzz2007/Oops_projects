package HospitalManagementSystem;

class HospitalMember {
    protected String name;
    protected int age;
    static String hospitalName = "City Care Hospital";

    public HospitalMember(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public final void hospitalRules() {
        System.out.println("Follow hospital hygiene rules.");
    }

    public static void displayHospitalName() {
        System.out.println("Hospital: " + hospitalName);
    }
}