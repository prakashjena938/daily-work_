package loose_coupling;

class car {
    private engine engine;

    car(engine engine) {
        this.engine = engine;
    }

    public void run() {

        if (engine.start() >= 2) {
            System.out.println("car runs on diesel..................");
        } else {
            System.out.println("car runs on petrol............");
        }
    }
}
