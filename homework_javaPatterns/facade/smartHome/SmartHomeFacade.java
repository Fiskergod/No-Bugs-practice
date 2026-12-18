package homework_javaPatterns.facade.smartHome;

public class SmartHomeFacade {
    Light light = new Light();
    Conditioner conditioner = new Conditioner();
    SecuritySystem securitySystem = new SecuritySystem();

    public void turnOnAllSystems() {
        System.out.println("Включение всех устройств: ");

        light.turnOnLight();
        conditioner.turnOnConditioner();
        securitySystem.turnOnSecuritySystem();
    }

    public void turnOffAllSystems() {
        System.out.println("Выключение всех устройств: ");

        light.turnOffLight();
        conditioner.turnOffConditioner();
        securitySystem.turnOffSecuritySystem();
    }
}