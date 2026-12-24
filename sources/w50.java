// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class w50 {
    public static final w50 a;
    public static final w50 b;
    public static final /* synthetic */ w50[] c;

    static {
        w50 w50Var = new w50("DISABLED", 0);
        a = w50Var;
        w50 w50Var2 = new w50("RNNOISE", 1);
        b = w50Var2;
        c = new w50[]{w50Var, w50Var2};
    }

    public static w50 valueOf(String str) {
        return (w50) Enum.valueOf(w50.class, str);
    }

    public static w50[] values() {
        return (w50[]) c.clone();
    }
}
