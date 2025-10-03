import java.util.ArrayList;
import java.util.List;

public class AnimalManager {
    private List<Animal> animals = new ArrayList<>();

    public void addAnimal( Animal a) throws InvalidNameException{
        if(a.getName() == null || a.getName().isBlank()){
            throw  new InvalidNameException("name cannot be empty");
        }
        animals.add(a);
        System.out.println("animal added successfully");
    }
    public void listAnimals(){
        if(animals.isEmpty()) {
            System.out.println(" no animals registered");
        }else {
          for (Animal a :animals) {
              System.out.print("[" + a.getClass().getSimpleName() + "] Name: " + a.getName() + " - Sound: ");
              a.sound();
          }
        }
    }
}
