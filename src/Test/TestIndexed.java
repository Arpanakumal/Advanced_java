package Test;

import JavaBean.IndexedProperty;
public class TestIndexed {
   public static void main(String[] args) {
        IndexedProperty i1=new IndexedProperty();
        i1.setCountry(0,"Nepal");
        i1.setCountry(1,"India");
        i1.setCountry(2,"Bhutan");
        i1.setCountry(3,"Japan");
        i1.setCountry(4,"Korea");
        for(int i=0;i<5;i++)
            System.out.println(i1.getCountry(i));
    }
}