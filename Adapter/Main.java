package Adapter;

public class Main {
    public static void main(String[] args) {
        XmlDataProvider xmlProv = new XmlDataProvider();
        CsvDataProvider csvProv = new CsvDataProvider();

        IReports xmlAdapter = new XmlDataProviderAdapter(xmlProv);
        IReports csvAdapter = new CsvDataProviderAdapter(csvProv);

        String rawData = "Arijit:29";

        Client client = new Client();

        client.getReport(xmlAdapter, rawData);
        client.getReport(csvAdapter, rawData);
    }

}
