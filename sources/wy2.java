// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class wy2 {
    public static final wy2 a;
    public static final wy2 b;
    public static final wy2 c;
    public static final wy2 d;
    public static final wy2 e;
    public static final /* synthetic */ wy2[] f;

    static {
        wy2 wy2Var = new wy2("CPU_ACQUIRED", 0);
        a = wy2Var;
        wy2 wy2Var2 = new wy2("BLOCKING", 1);
        b = wy2Var2;
        wy2 wy2Var3 = new wy2("PARKING", 2);
        c = wy2Var3;
        wy2 wy2Var4 = new wy2("DORMANT", 3);
        d = wy2Var4;
        wy2 wy2Var5 = new wy2("TERMINATED", 4);
        e = wy2Var5;
        f = new wy2[]{wy2Var, wy2Var2, wy2Var3, wy2Var4, wy2Var5};
    }

    public static wy2 valueOf(String str) {
        return (wy2) Enum.valueOf(wy2.class, str);
    }

    public static wy2[] values() {
        return (wy2[]) f.clone();
    }
}
