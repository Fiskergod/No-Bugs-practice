package homework_javaPatterns.facade.smartHome;

public class Main {
    static void main(String[] args) {
        SmartHomeFacade smartHome = new SmartHomeFacade();

        smartHome.turnOnAllSystems();
        smartHome.turnOffAllSystems();
    }
}