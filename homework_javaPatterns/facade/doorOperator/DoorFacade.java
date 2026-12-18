package homework_javaPatterns.facade.doorOperator;

public class DoorFacade {
    private DoorOpener doorOpener = new DoorOpener();
    private DoorCloser doorCloser = new DoorCloser();
    private DoorBlocker doorBlocker = new DoorBlocker();

    public void openDoor() {
        doorOpener.open();
    }

    public void closeDoor() {
        doorCloser.close();
    }

    public void blockDoor() {
        doorCloser.close();
        doorBlocker.block();
    }
}