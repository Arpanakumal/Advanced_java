package JavaBeans;

import java.beans.*;

public class ConstraintProperty {

    private String name;

    private PropertyChangeSupport pcs = new PropertyChangeSupport(this);
    private VetoableChangeSupport vcs = new VetoableChangeSupport(this);

    // Add listeners
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }

    public void addVetoableChangeListener(VetoableChangeListener listener) {
        vcs.addVetoableChangeListener(listener);
    }

    // Getter
    public String getName() {
        return name;
    }

    // Setter with constraint
    public void setName(String name) throws PropertyVetoException {
        String oldName = this.name;

        // Fire vetoable change FIRST
        vcs.fireVetoableChange("name", oldName, name);

        // If not vetoed, change value
        this.name = name;

        // Fire property change
        pcs.firePropertyChange("name", oldName, name);
    }
}
