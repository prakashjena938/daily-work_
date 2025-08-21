class bird{
    public void color(){
        System.out.println("color is red");
    }
}
class animal extends bird {
     
}

class inherit{
    public static void main(String[] args) {
        animal animal = new animal();
        bird bird = new animal();
        bird.color();
        animal.color();
    }

}