// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class yy9 {
    public static final yy9 a;
    public static final yy9 b;
    public static final yy9 c;
    public static final /* synthetic */ yy9[] d;

    static {
        yy9 yy9Var = new yy9("NETWORK_UNMETERED", 0);
        a = yy9Var;
        yy9 yy9Var2 = new yy9("DEVICE_IDLE", 1);
        b = yy9Var2;
        yy9 yy9Var3 = new yy9("DEVICE_CHARGING", 2);
        c = yy9Var3;
        d = new yy9[]{yy9Var, yy9Var2, yy9Var3};
    }

    public static yy9 valueOf(String str) {
        return (yy9) Enum.valueOf(yy9.class, str);
    }

    public static yy9[] values() {
        return (yy9[]) d.clone();
    }
}
