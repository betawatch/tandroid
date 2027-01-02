// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wo9 {
    public static final wo9 a;
    public static final wo9 b;
    public static final wo9 c;
    public static final /* synthetic */ wo9[] d;

    static {
        wo9 wo9Var = new wo9("HIGH", 0);
        a = wo9Var;
        wo9 wo9Var2 = new wo9("MEDIUM", 1);
        b = wo9Var2;
        wo9 wo9Var3 = new wo9("LOW", 2);
        c = wo9Var3;
        d = new wo9[]{wo9Var, wo9Var2, wo9Var3};
    }

    public static wo9 valueOf(String str) {
        return (wo9) Enum.valueOf(wo9.class, str);
    }

    public static wo9[] values() {
        return (wo9[]) d.clone();
    }
}
