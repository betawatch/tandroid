// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xt3 {
    public static final xt3 a;
    public static final xt3 b;
    public static final xt3 c;
    public static final /* synthetic */ xt3[] d;

    static {
        xt3 xt3Var = new xt3("NONE", 0);
        a = xt3Var;
        xt3 xt3Var2 = new xt3("VERTICAL", 1);
        b = xt3Var2;
        xt3 xt3Var3 = new xt3("FULL", 2);
        c = xt3Var3;
        d = new xt3[]{xt3Var, xt3Var2, xt3Var3};
    }

    public static xt3 valueOf(String str) {
        return (xt3) Enum.valueOf(xt3.class, str);
    }

    public static xt3[] values() {
        return (xt3[]) d.clone();
    }
}
