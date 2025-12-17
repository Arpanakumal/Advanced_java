package JavaBean;


import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;
public class BoundExample implements Serializable {
    private String name;
    private PropertyChangeSupport s1;
    public BoundExample(){
        s1=new PropertyChangeSupport(this);
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        String newName=this.name;
        this.name = name;
        s1.firePropertyChange("New name",newName,name);
    }
    public void addPropertyChangeListener(PropertyChangeListener l1){
        s1.addPropertyChangeListener(l1);
    }
    public void removePropertyChangeListener(PropertyChangeListener l1){
        s1.removePropertyChangeListener(l1);
    }
}