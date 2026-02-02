public class Plant {
    public int numWeeksOld;
    public String color;
    public boolean isEdible;
    Plant(int pnumWeeksOld, String pcolor, boolean pisEdible){
        color=pcolor;
        isEdible=pisEdible;
        numWeeksOld=pnumWeeksOld;
    }
    public void printInfo(){
        System.out.println("The plant is "+numWeeksOld+" weeks old. The color of the plant is "+color+". The fact that the plant is edible is "+isEdible+". ");
    }
}
