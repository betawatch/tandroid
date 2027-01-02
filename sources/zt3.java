// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zt3 {
    public static final zt3 a;
    public static final zt3 b;
    public static final zt3 c;
    public static final /* synthetic */ zt3[] d;

    static {
        zt3 zt3Var = new zt3("NONE", 0);
        a = zt3Var;
        zt3 zt3Var2 = new zt3("VERTICAL", 1);
        b = zt3Var2;
        zt3 zt3Var3 = new zt3("FULL", 2);
        c = zt3Var3;
        d = new zt3[]{zt3Var, zt3Var2, zt3Var3};
    }

    public static zt3 valueOf(String str) {
        return (zt3) Enum.valueOf(zt3.class, str);
    }

    public static zt3[] values() {
        return (zt3[]) d.clone();
    }
}
