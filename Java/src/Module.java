public interface Module {
    void initialize();
    void onEvent(Event event);
    String getName();
}
