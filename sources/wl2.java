// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wl2 {
    public static final wl2 a;
    public static final /* synthetic */ wl2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    wl2 EF0;

    static {
        wl2 wl2Var = new wl2("NONE", 0);
        wl2 wl2Var2 = new wl2("ALL_JSON_OBJECTS", 1);
        wl2 wl2Var3 = new wl2("POLYMORPHIC", 2);
        a = wl2Var3;
        b = new wl2[]{wl2Var, wl2Var2, wl2Var3};
    }

    public static wl2 valueOf(String str) {
        return (wl2) Enum.valueOf(wl2.class, str);
    }

    public static wl2[] values() {
        return (wl2[]) b.clone();
    }
}
