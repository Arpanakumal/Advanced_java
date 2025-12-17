package Test;

import JavaBean.BoundExample;
import java.beans.*;
public class TestBound {
     public static void main(String[] args) {
        BoundExample e1=new BoundExample();
        e1.addPropertyChangeListener(evt -> {
            System.out.println("Property changed:"+evt.getOldValue()+" "+evt.getNewValue());
        });
        e1.setName("Arpanas");
        e1.setName("Amyless");
        e1.setName("Sonus");
        e1.setName("Shailys");
    }
}
