// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class x11 {
    public static final x11 a;
    public static final x11 b;
    public static final x11 c;
    public static final /* synthetic */ x11[] d;

    static {
        x11 x11Var = new x11("SUSPEND", 0);
        a = x11Var;
        x11 x11Var2 = new x11("DROP_OLDEST", 1);
        b = x11Var2;
        x11 x11Var3 = new x11("DROP_LATEST", 2);
        c = x11Var3;
        d = new x11[]{x11Var, x11Var2, x11Var3};
    }

    public static x11 valueOf(String str) {
        return (x11) Enum.valueOf(x11.class, str);
    }

    public static x11[] values() {
        return (x11[]) d.clone();
    }
}
