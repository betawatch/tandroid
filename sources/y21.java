// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y21 {
    public static final y21 a;
    public static final y21 b;
    public static final y21 c;
    public static final /* synthetic */ y21[] d;

    static {
        y21 y21Var = new y21("SUSPEND", 0);
        a = y21Var;
        y21 y21Var2 = new y21("DROP_OLDEST", 1);
        b = y21Var2;
        y21 y21Var3 = new y21("DROP_LATEST", 2);
        c = y21Var3;
        d = new y21[]{y21Var, y21Var2, y21Var3};
    }

    public static y21 valueOf(String str) {
        return (y21) Enum.valueOf(y21.class, str);
    }

    public static y21[] values() {
        return (y21[]) d.clone();
    }
}
