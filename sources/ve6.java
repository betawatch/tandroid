// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ve6 {
    public static final ve6 a;
    public static final ve6 b;
    public static final ve6 c;
    public static final ve6 d;
    public static final ve6 e;
    public static final /* synthetic */ ve6[] f;

    static {
        ve6 ve6Var = new ve6("DESTROYED", 0);
        a = ve6Var;
        ve6 ve6Var2 = new ve6("INITIALIZED", 1);
        b = ve6Var2;
        ve6 ve6Var3 = new ve6("CREATED", 2);
        c = ve6Var3;
        ve6 ve6Var4 = new ve6("STARTED", 3);
        d = ve6Var4;
        ve6 ve6Var5 = new ve6("RESUMED", 4);
        e = ve6Var5;
        f = new ve6[]{ve6Var, ve6Var2, ve6Var3, ve6Var4, ve6Var5};
    }

    public static ve6 valueOf(String str) {
        return (ve6) Enum.valueOf(ve6.class, str);
    }

    public static ve6[] values() {
        return (ve6[]) f.clone();
    }
}
