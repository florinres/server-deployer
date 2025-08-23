package server.deployserver;

import java.util.ResourceBundle;

public class ResourceLoader {
    public final java.util.Map<String, String> messages = new java.util.HashMap<>();
    public static final ResourceLoader INSTANCE = new ResourceLoader();
    private ResourceLoader() {
        ResourceBundle bundle = ResourceBundle.getBundle("server.deployserver.stringutils.strings");
        for (String key : bundle.keySet()) {

            messages.put(key, bundle.getString(key));
        }
    }

    public String get(String key) {
        return messages.getOrDefault(key, null);
    }
}
