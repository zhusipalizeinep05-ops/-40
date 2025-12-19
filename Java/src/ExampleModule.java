public class ExampleModule implements Module {
    private String name;
    private Mediator mediator;

    public ExampleModule(String name, Mediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    @Override
    public void initialize() {
        System.out.println("Инициализация модуля: " + name);
    }

    @Override
    public void onEvent(Event event) {
        System.out.println(name + " получил событие [" + event.getType() + "]: " + event.getMessage());
    }

    @Override
    public String getName() {
        return name;
    }

    public void sendEvent(String type, String message) {
        Event event = new Event(type, message);
        mediator.sendEvent(event, this);
    }
}
