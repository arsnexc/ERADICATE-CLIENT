package dev.sober.setting.lite;

import io.eradicate.client.module.Setting;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

/**
 * Base of the lightweight settings used by the dusk-tier modules. A lite
 * setting owns its value directly and lazily builds the shared
 * {@link Setting} the GUI renders; changes made through the GUI fire
 * {@link #notifyChanged()} to the registered listeners. Visibility gates and
 * session-only values are carried here and applied to the built setting.
 */
public abstract class LiteSetting {

    private final String name;
    private final List<Runnable> listeners = new ArrayList<>();
    private BooleanSupplier visible = () -> true;
    private Setting<?> built;
    private long revision;
    private boolean sessionOnly;

    protected LiteSetting(String name) {
        this.name = name;
    }

    public final String name() {
        return name;
    }

    public final String id() {
        return name;
    }

    public LiteSetting onChange(Runnable runnable) {
        listeners.add(runnable);
        return this;
    }

    public LiteSetting visibleWhen(BooleanSupplier supplier) {
        this.visible = supplier;
        if (built != null) {
            built.setVisible(supplier);
        }
        return this;
    }

    public final boolean isVisible() {
        return visible.getAsBoolean();
    }

    public final long revision() {
        return revision;
    }

    public final LiteSetting privateValue() {
        return this;
    }

    public final LiteSetting sessionOnly() {
        this.sessionOnly = true;
        return this;
    }

    public final boolean isSessionOnly() {
        return sessionOnly;
    }

    public void resetToDefault() {
        if (built != null) {
            built.reset();
        }
    }

    protected final void notifyChanged() {
        revision++;
        for (Runnable listener : listeners) {
            listener.run();
        }
    }

    protected abstract Setting<?> create();

    public final Setting<?> build() {
        if (built == null) {
            built = create();
            built.setVisible(visible);
        }
        return built;
    }
}
