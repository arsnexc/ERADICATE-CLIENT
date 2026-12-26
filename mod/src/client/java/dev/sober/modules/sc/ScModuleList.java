package dev.sober.modules.sc;

import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;

public final class ScModuleList extends ScWidget {

    public enum Sort {
        Length,
        Alphabetical
    }

    public final EnumSetting<Sort> sort;
    public final BoolSetting info;

    public ScModuleList() {
        super("Module List", "Active modules on a glass card.", 6, 6, true, false);
        group("Module List");
        sort = add(new EnumSetting<>("Sort", "How the list is ordered.", Sort.Length));
        info = add(new BoolSetting("Module Info", "Shows each module's extra info next to its name.", true));
        style();
    }
}
