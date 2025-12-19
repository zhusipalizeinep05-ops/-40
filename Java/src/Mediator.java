import java.util.ArrayList;
import java.util.List;

public class Mediator {
    private List<Module> modules = new ArrayList<>();

    public void registerModule(Module module) {
        modules.add(ExampleModulemodule);
        module.initialize();
        System.out.println("Модуль зарегистрирован: " + module.getName());
    }

    public void sendEvent(Event event, Module sender) {
        for (Module module : modules) {
            if (module != sender) {
                module.onEvent(event);
            }
        }
    }
}
