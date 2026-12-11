public class CarController {
    private final CarModel model;
    private final CarView frame;

    public CarController(CarModel model, CarView frame) {
        this.model = model;
        this.frame = frame;
        handleInput();
    }

    // Connects every button in the view to a method in the model
    private void handleInput() {
        frame.getGasButton().addActionListener(e -> model.gas(frame.getGasAmount()));
        frame.getBrakeButton().addActionListener(e -> model.brake(frame.getGasAmount()));
        frame.getLeftButton().addActionListener(e -> model.turnLeft());
        frame.getRightButton().addActionListener(e -> model.turnRight());
        frame.getTurboOnButton().addActionListener(e -> model.turboOn());
        frame.getTurboOffButton().addActionListener(e -> model.turboOff());
        frame.getStartButton().addActionListener(e -> model.startAllCars());
        frame.getStopButton().addActionListener(e -> model.stopAllCars());
        frame.getAddCarButton().addActionListener(e -> model.addRandomCar());
        frame.getRemoveCarButton().addActionListener(e -> model.removeCar());
    }

}
