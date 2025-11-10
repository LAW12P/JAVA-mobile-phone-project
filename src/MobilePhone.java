public class MobilePhone {
    private String brand;
    private String model;
    private double screenSize;
    private String os;
    private int camReso;
    private SimCard simCard;
    private Ram ram;
    private Processor processor;

    public MobilePhone(String brand, String model, double screenSize, String os,
                      int camReso, SimCard simCard){
        this.brand = brand;
        this.model = model;
        this.screenSize = screenSize;
        this.os = os;
        this.camReso = camReso;
        this.simCard = simCard;
        processor = new Processor("Intel", 4);
        ram = new Ram(128, 75);
    }
    public String getBrand(){
        return this.brand;
    }
    public String getModel(){
        return this.model;
    }
    public double getScreenSize(){
        return this.screenSize;
    }
    public String getOs(){
        return this.os;
    }
    public int getCamReso(){
        return this.camReso;
    }
    public SimCard getSimCard(){
        return this.simCard;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    public void setSimCard(SimCard simCard){
        this.simCard = simCard;
    }
    
}
