import java.util.ArrayList;
import java.util.Random;

public class Printer {

    private String name;
    private int numberOfPaper;
    private boolean colour;
    private boolean doubleSided;

    private ArrayList<PrintJob> jobQueue;

    Printer(String name, int numberOfPaper, boolean colour, boolean doubleSided) {
        this.name = name;
        this.numberOfPaper = numberOfPaper;
        this.colour = colour;
        this.doubleSided = doubleSided;
        this.jobQueue = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getNumberOfPaper() {
        return numberOfPaper;
    }

    public boolean getColour() {
        return colour;
    }

    public boolean getDoubleSided() {
        return doubleSided;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumberOfPaper(int paper) {
        this.numberOfPaper = paper;
    }

    public void setColour(boolean colour) {
        this.colour = colour;
    }

    public void setDoubleSided(boolean doubleSided) {
        this.doubleSided = doubleSided;
    }

    public void addJobToQueue(PrintJob job) {

        this.jobQueue.add(job);

        System.out.println(job.name + " added to queue.");
        System.out.println("Position in queue: " + jobQueue.size());

        this.printMultipleJobs();
    }

    public void printMultipleJobs() {
        Random random = new Random();
        int numberJobs = random.nextInt(this.jobQueue.size() + 1);
        if (jobQueue.size() == 0) {
            return;
            // this.queue.isEmpty();
        }

        while (numberJobs > 0 && jobQueue.size() > 0) {
            // for(int i =0; i<numJobs; i++)
            PrintJob job = this.jobQueue.remove(0);

            this.printJob(job);

            numberJobs--;
        }

        if (jobQueue.size() > 0) {
            System.out.println("Printer is busy.");
            System.out.println(jobQueue.size() + " jobs remaining in queue.");
        }
    }

    public void printJob(PrintJob job) {

        if (job.isColour && !colour) {
            System.out.println("Cannot print " + job.name + ". Colour not supported.");
            return;
        }

        else if (job.isDoubleSided && !doubleSided) {
            System.out.println("Cannot print " + job.name + ". Double sided not supported.");
            return;
        }

        else if (this.numberOfPaper < job.numberPages) {
            System.out.println("Cannot print " + job.name + ". Not enough paper.");
            return;
        } else {

            this.numberOfPaper -= job.numberPages;

            System.out.println("Printing: " + job);
        }
    }

    public void restockPaper(int amount) {
        numberOfPaper += amount;
    }

    public String toString() {
        return "Printer Name: " + name + ", Paper: " + numberOfPaper + ", Colour: " + colour + ", Double Sided: "
                + doubleSided;
    }
}

class PrintJob {

    String name;
    String content;
    int numberPages;
    boolean isColour;
    boolean isDoubleSided;

    PrintJob(String name, String content, int numberPages, boolean isColour, boolean isDoubleSided) {
        this.name = name;
        this.content = content;
        this.numberPages = numberPages;
        this.isColour = isColour;
        this.isDoubleSided = isDoubleSided;
    }

    public String toString() {
        return "Name: " + name + ", Content: " + content;
    }
}

class PrinterTest {

    public static void main(String[] args) {

        Printer printer = new Printer("Canon", 100, true, true);

        PrintJob job1 = new PrintJob(
                "Assignment", "Java Assignment", 10, true, false);

        PrintJob job2 = new PrintJob("Report", "Business Report", 20, true, true);
        printer.addJobToQueue(job1);
        printer.addJobToQueue(job2);

    }
}

class TestRand {
    public static void main(String[] args) {
        Random rand = new Random();

        for (int i = 0; i < 10; i++) {
            System.out.println(rand.nextInt(6) + 1);
        }
    }
}