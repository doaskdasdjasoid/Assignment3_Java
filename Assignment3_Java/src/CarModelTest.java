public class CarModelTest {
    private static void check(boolean condition, String name) {
        if (!condition) throw new AssertionError(name);
        System.out.println("SUCCESS: " + name);
    }
    public static void main(String[] args) {
        CarModel model = new CarModel(800, 560);
        int[] updates = {0};
        model.addObserver(() -> updates[0]++);
        model.removeCar();
        check(model.getCars().isEmpty() && updates[0] == 0, "Remove from empty list");
        for (int i = 0; i < 12; i++) model.addRandomCar();
        check(model.getCars().size() == 10 && updates[0] == 10, "Maximum 10 cars and observer notifications");
        Car last = model.getCars().get(9);
        model.removeCar();
        check(model.getCars().size() == 9 && !model.getCars().contains(last), "Remove last car");
        for (int i = 0; i < 12; i++) model.removeCar();
        check(model.getCars().isEmpty() && updates[0] == 20, "Remove all cars safely");
        model.addRandomCar();
        check(model.getCars().size() == 1, "Add after removing all cars");
        model.gas(50);
        model.update();
        check(updates[0] == 22, "Update notifies observer");
    }
}
