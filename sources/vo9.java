// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vo9 {
    public static final vo9 a;
    public static final vo9 b;
    public static final /* synthetic */ vo9[] c;

    static {
        vo9 vo9Var = new vo9("FRONT", 0);
        a = vo9Var;
        vo9 vo9Var2 = new vo9("BACK", 1);
        b = vo9Var2;
        c = new vo9[]{vo9Var, vo9Var2};
    }

    public static vo9 valueOf(String str) {
        return (vo9) Enum.valueOf(vo9.class, str);
    }

    public static vo9[] values() {
        return (vo9[]) c.clone();
    }
}
