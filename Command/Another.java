package Command;

import java.util.ArrayList;
import java.util.List;

// 1. Command Interface
interface Command {
    void execute();
    void undo(); // Command pattern ki asli power
}

// 2. Receiver (The worker who knows HOW to do the job)
class VideoProcessor {
    public void convertTo1080p() { System.out.println("Processing: Converting video to 1080p..."); }
    public void generateThumbnail() { System.out.println("Processing: Generating high-res thumbnail..."); }
}

// 3. Concrete Commands (The "Dabba" that wraps the request)
class CompressVideoCommand implements Command {
    private VideoProcessor processor;

    public CompressVideoCommand(VideoProcessor p) { this.processor = p; }

    @Override
    public void execute() { processor.convertTo1080p(); }

    @Override
    public void undo() { System.out.println("Undo: Deleting compressed files..."); }
}

class ThumbnailCommand implements Command {
    private VideoProcessor processor;

    public ThumbnailCommand(VideoProcessor p) { this.processor = p; }

    @Override
    public void execute() { processor.generateThumbnail(); }

    @Override
    public void undo() { System.out.println("Undo: Deleting generated thumbnail..."); }
}

// 4. Invoker (The one who triggers the command - like a Job Scheduler)
class JobScheduler {
    private List<Command> queue = new ArrayList<>();

    public void addJob(Command cmd){
        queue.add(cmd);
    }

    public void runJobs(){
        for(Command cmd : queue){
            cmd.execute();
        }

        queue.clear();
    }
}

public class Another {
    public static void main(String[] args) {
        VideoProcessor engine = new VideoProcessor();
        JobScheduler scheduler = new JobScheduler();

        // Wrap requests into objects
        Command job1 = new CompressVideoCommand(engine);
        Command job2 = new ThumbnailCommand(engine);

        // Schedule them (Queueing)
        scheduler.addJob(job1);
        scheduler.addJob(job2);

        
        // Execute when server has free resources
        System.out.println("--- Server starts background processing ---");
        scheduler.runJobs();

        System.out.println("User: Video uploaded. Server: Jobs scheduled.");
    }
}
