package Prototype;
import java.util.ArrayList;
import java.util.List;

public class NetworkConnection implements Cloneable {
    private String ip;
    private int port;
    private String importantData;
    private List<String> dataLists = new ArrayList<>();

    public String getIp() {
        return ip;
    }
    public void setIp(String ip) {
        this.ip = ip;
    }
    public List<String> getDataLists() {
        return dataLists;
    }
    public void setDataLists(List<String> dataLists) {
        this.dataLists = dataLists;
    }
    public int getPort() {
        return port;
    }
    public void setPort(int port) {
        this.port = port;
    }
    public String getImportantData() {
        return importantData;
    }
    public void setImportantData(String importantData) {
        this.importantData = importantData;
    }

    public void loadVeryImportantData() {
        try {
            // Simulate loading data from a database or external source
            Thread.sleep(5000); // Simulate delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        getDataLists().add("Data1");
        getDataLists().add("Data2");    
        getDataLists().add("Data3");
        this.importantData = "This is some very important data that takes time to load.";
    }

    @Override
    public String toString() {
        return "NetworkConnection{" +
                "ip='" + ip + '\'' +
                ", port=" + port +
                ", importantData='" + importantData + '\'' +
                ", dataLists=" + dataLists +
                '}';
    }

    protected NetworkConnection clone() {
        // try{
            NetworkConnection cloned = new NetworkConnection();
            cloned.setIp(this.getIp());
            cloned.setPort(this.getPort());
            cloned.setImportantData(this.getImportantData());

            // Deep copy of the dataLists to ensure that the cloned instance has its own separate list
            // for(String data : this.getDataLists()) {
            //     cloned.getDataLists().add(data);
            // }
            cloned.setDataLists(new ArrayList<>(this.getDataLists())); // Using ArrayList constructor for deep copy
            // cloned.getDataLists().addAll(this.getDataLists()); // Alternative way to deep copy the list

            return cloned;
        // }catch(CloneNotSupportedException e){
        //     e.printStackTrace();
        //     return null;
        // }
    }
}
