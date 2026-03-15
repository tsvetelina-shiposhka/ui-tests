package context;

import org.springframework.stereotype.Component;
import lombok.Getter;
import java.util.HashMap;
import java.util.Map;

@Component
public class FeatureContext {
    private static final ThreadLocal<Map<String, Object>> CONTEXT = ThreadLocal.withInitial(HashMap::new);

    @Getter
    private static FeatureContext instance;

    public FeatureContext() {
        instance = this;
    }

    public void set(String key, Object value) {
        CONTEXT.get().put(key, value);
    }

    public Object get(String key) {
        return CONTEXT.get().get(key);
    }

    public <T> T get(String key, Class<T> type) {
        Object value = CONTEXT.get().get(key);
        return value != null ? (T) value : null;
    }

    public <T> T getOrDefault(String key, T defaultValue) {
        Object value = CONTEXT.get().get(key);
        return value != null ? (T) value : defaultValue;
    }

    public boolean contains(String key) {
        return CONTEXT.get().containsKey(key);
    }

    public void remove(String key) {
        CONTEXT.get().remove(key);
    }

    /**
     * Clears the feature context. Call this in @Before hook when feature URI changes.
     */
    public void clear() {
        CONTEXT.get().clear();
    }
}