package JavaBean;

import java.io.Serializable;
public class IndexedProperty implements Serializable {
    private String []Country=new String[5];
    public String getCountry(int index) {
        return Country[index];
    }
    public void setCountry(int index,String Country) {
        this.Country[index]=Country;
    }
}
