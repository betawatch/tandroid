// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xy9 {
    public static final xy9 a;
    public static final xy9 b;
    public static final xy9 c;
    public static final /* synthetic */ xy9[] d;

    static {
        xy9 xy9Var = new xy9("NETWORK_UNMETERED", 0);
        a = xy9Var;
        xy9 xy9Var2 = new xy9("DEVICE_IDLE", 1);
        b = xy9Var2;
        xy9 xy9Var3 = new xy9("DEVICE_CHARGING", 2);
        c = xy9Var3;
        d = new xy9[]{xy9Var, xy9Var2, xy9Var3};
    }

    public static xy9 valueOf(String str) {
        return (xy9) Enum.valueOf(xy9.class, str);
    }

    public static xy9[] values() {
        return (xy9[]) d.clone();
    }
}
