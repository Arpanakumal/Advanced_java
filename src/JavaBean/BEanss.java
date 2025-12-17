package JavaBean;

import java.io.Serializable;
public  class BEanss implements Serializable {
    private String name;
    public String getName(){
        return name;
    }
    public void setName(String Name){
        this.name=Name;
    }
    public BEanss(){

    }
}