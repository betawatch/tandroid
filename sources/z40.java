// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class z40 {
    public static final z40 a;
    public static final z40 b;
    public static final /* synthetic */ z40[] c;

    static {
        z40 z40Var = new z40("DISABLED", 0);
        a = z40Var;
        z40 z40Var2 = new z40("RNNOISE", 1);
        b = z40Var2;
        c = new z40[]{z40Var, z40Var2};
    }

    public static z40 valueOf(String str) {
        return (z40) Enum.valueOf(z40.class, str);
    }

    public static z40[] values() {
        return (z40[]) c.clone();
    }
}
