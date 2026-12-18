// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class w40 {
    public static final w40 a;
    public static final w40 b;
    public static final /* synthetic */ w40[] c;

    static {
        w40 w40Var = new w40("DISABLED", 0);
        a = w40Var;
        w40 w40Var2 = new w40("RNNOISE", 1);
        b = w40Var2;
        c = new w40[]{w40Var, w40Var2};
    }

    public static w40 valueOf(String str) {
        return (w40) Enum.valueOf(w40.class, str);
    }

    public static w40[] values() {
        return (w40[]) c.clone();
    }
}
