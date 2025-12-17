package JavaBean;

import java.io.Serializable;
public class  SimpleProperty implements Serializable {
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public SimpleProperty(){

    }
    public String toString() {
        return "Name="+name;
    }
}


