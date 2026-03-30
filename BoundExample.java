package bound;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class BoundExample {
    private String name;
    private PropertyChangeSupport support;

    public BoundExample() {
        support = new PropertyChangeSupport(this);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void setName(String newName) {
        String oldName = this.name;
        this.name = newName;
        support.firePropertyChange("name", oldName, newName);
    }
}
