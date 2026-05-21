package Adapter;

interface IReports {
    String getJsonData(String data);
}

// Third party library
class XmlDataProvider {
    String getXmlData(String data) {
        int sep = data.indexOf(':');
        String name = data.substring(0, sep);
        String id = data.substring(sep + 1);
        // Build an XML representation
        return "<user>"
                + "<name>" + name + "</name>"
                + "<id>" + id + "</id>"
                + "</user>";
    }
}

// Third party library
class CsvDataProvider {
    String getCsvData(String data) {
        return data.replace(":", ",");
    }
}

// Adapter class
class XmlDataProviderAdapter implements IReports {
    XmlDataProvider xmlProvider;

    public XmlDataProviderAdapter(XmlDataProvider provider) {
        this.xmlProvider = provider;
    }

    public String getJsonData(String data) {
        String xml = xmlProvider.getXmlData(data);

        // 2. Naïvely parse out <name> and <id> values
        int startName = xml.indexOf("<name>") + 6;
        int endName = xml.indexOf("</name>");
        String name = xml.substring(startName, endName);

        int startId = xml.indexOf("<id>") + 4;
        int endId = xml.indexOf("</id>");
        String id = xml.substring(startId, endId);

        // 3. Build and return JSON
        return "{\"name\":\"" + name + "\", \"id\":" + id + "}";
    }
}

// Adapter class
class CsvDataProviderAdapter implements IReports {
    CsvDataProvider csvProvider;

    public CsvDataProviderAdapter(CsvDataProvider provider) {
        this.csvProvider = provider;
    }

    public String getJsonData(String data) {
        String csv = csvProvider.getCsvData(data);

        String[] parts = csv.split(",");
        String name = parts[0];
        String id = parts[1];

        return "{\"name\":\"" + name + "\", \"id\":" + id + "}";
    }
}

class Client {
    public void getReport(IReports report, String rawData) {
        System.out.println(report.getJsonData(rawData));
    }
}