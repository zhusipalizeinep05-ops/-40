public class Main {
    public static void main(String[] args) {
        Mediator mediator = new Mediator();

        ExampleModule moduleA = new ExampleModule("Модуль A", mediator);
        ExampleModule moduleB = new ExampleModule("Модуль B", mediator);
        ExampleModule moduleC = new ExampleModule("Модуль C", mediator);

        mediator.registerModule(moduleA);
        mediator.registerModule(moduleB);
        mediator.registerModule(moduleC);

        moduleA.sendEvent("Info", "Привет от Модуля A");

        moduleB.sendEvent("Warning", "Внимание от Модуля B");
    }
}
