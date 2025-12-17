package Test;

import JavaBeans.ConstraintProperty;
import java.beans.PropertyVetoException;

public class ConstraintTest {

    public static void main(String[] args) throws Exception {

        ConstraintProperty c1 = new ConstraintProperty();

        // Constrained property (veto)
        c1.addVetoableChangeListener(evt -> {
            String name = (String) evt.getNewValue();
            if (name == null || name.trim().isEmpty()) {
                throw new PropertyVetoException(
                        "Name cannot be empty", evt);
            }
        });

        // Bound property
        c1.addPropertyChangeListener(evt -> {
            System.out.println("Property Changed: "
                    + evt.getOldValue() + " -> " + evt.getNewValue());
        });

        c1.setName("Ram");
        c1.setName(" ARpana");     //  rejected
        c1.setName("RAju");
        c1.setName("RAja");
    }
}
