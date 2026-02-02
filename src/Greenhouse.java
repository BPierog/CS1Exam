public class Greenhouse {
    public String name;
    public boolean sprinklersOn;
    public int numberOfFlowers;
    public double randomNum;
    public static void main(String[] args) {
        Greenhouse greenhouse= new Greenhouse();
        System.out.println();     // for spacing
        System.out.println("Hello World! Good luck on your exams!");
    }
    Greenhouse(){
        name="Planting Parameters at the CSG";
        sprinklersOn=true;
        numberOfFlowers=31;
        System.out.println("Welcome to "+name+"! It is "+sprinklersOn+" that we are watering plants right now. We have "+numberOfFlowers+" flowers!");
        numberOfFlowers=10;
        System.out.println();   // for spacing
        System.out.println("Welcome to "+name+"! It is "+sprinklersOn+" that we are watering plants right now. We have "+numberOfFlowers+" flowers!");
        System.out.println();    // for spacing
        randomReplant();
        System.out.println();     // for spacing
        veggieOfTheDay("Broccoli");
        System.out.println();      // for spacing
        countFlowers();
        System.out.println();      // for spacing
        System.out.println();     //for spacing
        changeTemperature();
        Plant kimPlant = new Plant(3, "orange", true);
        System.out.println();     // for spacing
        kimPlant.printInfo();
        Plant myPlant = new Plant(2,"blue", false);
        System.out.println();    // for spacing
        myPlant.printInfo();
        System.out.println();    // for spacing
        starTriangle(7);
        System.out.println();     // for spacing
        perimeterTriangle(3);     //did not really do it


    }
    public void randomReplant(){
        int randomInt;
        randomInt=(int)(Math.random()*16);
        System.out.println("We are replanting "+randomInt+" vegetables today!");
    }
    public void veggieOfTheDay(String veggie){
        System.out.println("Today's chosen veggie is "+veggie+". ");
    }
    public void countFlowers(){
        for (int x=2; x<7;x++){
            System.out.println(x);
        }
        System.out.println();      // for spacing
        for(int x=20; x<111; x=x+30){
            System.out.println(x);
        }
        System.out.println();     // for spacing
        for(int x=8; x>=0; x--){
            System.out.print(x);
            System.out.print(", ");
        }
    }
    public void changeTemperature(){
        randomNum=Math.random();
        if(randomNum<.25){
            System.out.println("The temperature has decreased by 2 degrees");
        }else if(randomNum<.5){
            System.out.println("The temperature has decreased by 1 degree");
        }else if(randomNum<.75){
            System.out.println("The temperature has increased by 1 degree");
        }else{
            System.out.println("The temperature has increased by 2 degrees");
        }
    }
    public void starTriangle(int size){
        for(int x=1; x<=size; x++){
        for(int y=1; y<=x; y++){
            System.out.print(" * ");
        }
            System.out.println();
        }
    }
    public void perimeterTriangle(int size){
        for(int x=1; x<=size; x++) {
            for (int y = 1; y <= x; y++) {
                    System.out.print(" - ");
                }
                System.out.println();
            }


    }
}


