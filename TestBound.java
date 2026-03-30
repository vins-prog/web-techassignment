package bound;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class TestBound {
    public static void main(String[] args) {
        BoundExample obj = new BoundExample();

        obj.addPropertyChangeListener(new PropertyChangeListener() {
            public void propertyChange(PropertyChangeEvent evt) {
                System.out.println("Property changed: " + evt.getNewValue());
            }
        });

        obj.setName("John");
    }
}
