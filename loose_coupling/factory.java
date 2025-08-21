package loose_coupling;

class factory {
    public engine type(String a) {
        if (a.equalsIgnoreCase("petrol")) {
            return new petrol();
        }

        else if (a.equalsIgnoreCase("diesel")) {
            return new diesel();
        } else {
            return null;
        }
    }
}
