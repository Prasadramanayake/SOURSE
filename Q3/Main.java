package LW03.Q3;

public class Main {
    public static void main(String[] args) {
      Owner owner01 = new Owner();
      owner01.setOwnerName("Prasad");
      owner01.setPhoneNo("0760007951");
      Bicycle bike01 =new Bicycle(owner01);
        System.out.println(bike01.getOwner().getOwnerName());
        System.out.println(bike01.getOwner().getPhoneNo());

    }
}
