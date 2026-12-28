package gr.aueb.Objects;

public class ChildObject {
    public static void main(String[] args) {
        ParentObject po = new ParentObject();
        ParentObject secondPO = new ParentObject();

        po.setId(3);
        po.setName("Νίκος");
        po.setSurname("Αναγνωστόπουλος");

        secondPO.setId(7);
        secondPO.setName("Γιάννης");
        secondPO.setSurname("Αραμπατζής");

        System.out.println(po.getId());
        System.out.println(po.getName());
        System.out.println(po.getSurname());
        System.out.println(secondPO.getId());
        System.out.println(secondPO.getName());
        System.out.println(secondPO.getSurname());
    }


}
