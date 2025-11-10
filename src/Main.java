public class Main {
    public static void main(String[] args){
        SimCard sim1 = new SimCard(9821347, "1001101010010101");
        
        MobilePhone mobile1 = new MobilePhone("Redmi", "Note 13 Pro", 6.7, "HyperOS 2.0.206.0",
                                             200, sim1);    
    }
}