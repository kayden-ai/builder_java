class Computer {
    String processor;
    int ram;
    String hardDrive;
    String graphicsCard;
    String os;

    public void show() {
        System.out.println("Processor: " + processor);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Hard Drive: " + hardDrive);
        System.out.println("Graphics Card: " + graphicsCard);
        System.out.println("OS: " + os);
        System.out.println();
    }
}

interface ComputerBuilder {
    void buildProcessor();
    void buildRAM();
    void buildHardDrive();
    void buildGraphicsCard();
    void buildOS();
    Computer getComputer();
}

class GamingComputerBuilder implements ComputerBuilder {
    Computer c = new Computer();

    public void buildProcessor() {
        c.processor = "Intel i9";
    }

    public void buildRAM() {
        c.ram = 32;
    }

    public void buildHardDrive() {
        c.hardDrive = "1TB SSD";
    }

    public void buildGraphicsCard() {
        c.graphicsCard = "RTX 4080";
    }

    public void buildOS() {
        c.os = "Windows 11";
    }

    public Computer getComputer() {
        return c;
    }
}

class OfficeComputerBuilder implements ComputerBuilder {
    Computer c = new Computer();

    public void buildProcessor() {
        c.processor = "Intel i5";
    }

    public void buildRAM() {
        c.ram = 16;
    }

    public void buildHardDrive() {
        c.hardDrive = "512GB SSD";
    }

    public void buildGraphicsCard() {
        c.graphicsCard = "Integrated";
    }

    public void buildOS() {
        c.os = "Windows 10";
    }

    public Computer getComputer() {
        return c;
    }
}

class ComputerDirector {
    ComputerBuilder builder;

    public ComputerDirector(ComputerBuilder b) {
        builder = b;
    }

    public Computer build() {
        builder.buildProcessor();
        builder.buildRAM();
        builder.buildHardDrive();
        builder.buildGraphicsCard();
        builder.buildOS();
        return builder.getComputer();
    }
}

public class Main {
    public static void main(String[] args) {
        ComputerDirector director;

        director = new ComputerDirector(new GamingComputerBuilder());
        Computer gaming = director.build();
        System.out.println("Gaming Computer:");
        gaming.show();

        director = new ComputerDirector(new OfficeComputerBuilder());
        Computer office = director.build();
        System.out.println("Office Computer:");
        office.show();
    }
}