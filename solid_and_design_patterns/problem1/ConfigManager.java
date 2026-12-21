import java.util.Map;

public class ConfigManager {

    private final Map<String, String> settings;

    private ConfigManager() {
        settings = Map.of(
            "app.name", "Inventory",
            "db.url", "jdbc:mysql://localhost:3306/inventory"
        );
    }

    private static class Holder {
        private static final ConfigManager INSTANCE = new ConfigManager();
    }

    public static ConfigManager getInstance() {
        return Holder.INSTANCE;
    }

    public String get(String key) {
        return settings.get(key);
    }

    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> System.out.println(System.identityHashCode(ConfigManager.getInstance()));

        Thread first = new Thread(task);
        Thread second = new Thread(task);
        first.start();
        second.start();
        first.join();
        second.join();

        System.out.println(ConfigManager.getInstance().get("app.name"));
    }
}