package Visitor;

interface FileSystemVisitor {
    void visit(TextFile file);
    void visit(ImageFile file);
    void visit(VideoFile file);
}

abstract class FileSystemItem {
    protected String name;

    public FileSystemItem(String itemName) {
        this.name = itemName;
    }

    public String getName() {
        return name;
    }

    public abstract void accept(FileSystemVisitor visitor);
}

class TextFile extends FileSystemItem {
    private String content;
    private int size = 10;

    public TextFile(String fileName, String fileContent){
        super(fileName);
        this.content = fileContent;
    }

    public String getContent() {
        return content;
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        System.out.println("Accepting visitor for TEXT file: " + this + visitor + this.size);
        visitor.visit(this);
    }
}

class ImageFile extends FileSystemItem {
    
    public ImageFile(String fileName) {
        super(fileName);
    }
    
    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
    }
}

class VideoFile extends FileSystemItem {
    public VideoFile(String fileName) {
        super(fileName);
    }
    
    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
    }
}

// 1. Size calculation visitor
class SizeCalculationVisitor implements FileSystemVisitor {
    @Override
    public void visit(TextFile file) {
        System.out.println("Calculating size for TEXT file: " + file.getName());
    }

    @Override
    public void visit(ImageFile file) {
        System.out.println("Calculating size for IMAGE file: " + file.getName());
    }
    
    @Override
    public void visit(VideoFile file) {
        System.out.println("Calculating size for VIDEO file: " + file.getName());
    }
}

// 2. Compression Visitor
class CompressionVisitor implements FileSystemVisitor {
    @Override
    public void visit(TextFile file) {
        System.out.println("Compressing TEXT file: " + file.getName());
    }
    
    @Override
    public void visit(ImageFile file) {
        System.out.println("Compressing IMAGE file: " + file.getName());
    }
    
    @Override
    public void visit(VideoFile file) {
        System.out.println("Compressing VIDEO file: " + file.getName());
    }
}
// 3. Virus Scanning Visitor
class VirusScanningVisitor implements FileSystemVisitor {
    @Override
    public void visit(TextFile file) {
        System.out.println("Scanning TEXT file: " + file.getName());
    }
    
    @Override
    public void visit(ImageFile file) {
        System.out.println("Scanning IMAGE file: " + file.getName());
    }
    
    @Override
    public void visit(VideoFile file) {
        System.out.println("Scanning VIDEO file: " + file.getName());
    }
}

public class Main {
    public static void main(String[] args) {
        FileSystemItem text1 = new TextFile("Sample.pdf", "Lorem ipsum dolor sit amet");
        text1.accept(new SizeCalculationVisitor());
        text1.accept(new CompressionVisitor());
        text1.accept(new VirusScanningVisitor());

        FileSystemItem img1 = new ImageFile("sample.jpg");
        img1.accept(new SizeCalculationVisitor());
        img1.accept(new CompressionVisitor());
        img1.accept(new VirusScanningVisitor());
    }
}
