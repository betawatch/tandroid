// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xw9 {
    public static final xw9 a;
    public static final xw9 b;
    public static final xw9 c;
    public static final /* synthetic */ xw9[] d;

    static {
        xw9 xw9Var = new xw9("NETWORK_UNMETERED", 0);
        a = xw9Var;
        xw9 xw9Var2 = new xw9("DEVICE_IDLE", 1);
        b = xw9Var2;
        xw9 xw9Var3 = new xw9("DEVICE_CHARGING", 2);
        c = xw9Var3;
        d = new xw9[]{xw9Var, xw9Var2, xw9Var3};
    }

    public static xw9 valueOf(String str) {
        return (xw9) Enum.valueOf(xw9.class, str);
    }

    public static xw9[] values() {
        return (xw9[]) d.clone();
    }
}
