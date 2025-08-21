package loose_coupling;



public class Main {
    public static void main(String[] args) {
        inputt input = new inputt();
        factory factory = new factory();
          try {
            car  car = new car(factory.type(input.iin()));
            
        car.run();
          } catch (Exception e) {
            //  if the input is not mamong the two option then the catch will execute 
            System.out.println("please enter amont the the two option either diesel or petrol");
          }
        }
}