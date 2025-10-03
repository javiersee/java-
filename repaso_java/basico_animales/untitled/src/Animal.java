///  we are going to define an abstract class, which is a template but cannot  be instantiated
public abstract class Animal {
    String name;
    public Animal (String name ){
        this.name = name;
    }

    public String getName() {
        return name;
    }
    /// abstract method - must be implemented by subclasses
    public  abstract void sound();
}
