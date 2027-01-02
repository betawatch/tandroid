// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y79 {
    public static final y79 a;
    public static final y79 b;
    public static final /* synthetic */ y79[] c;

    /* JADX INFO: Fake field, exist only in values array */
    y79 EF0;

    static {
        y79 y79Var = new y79("FULL_BACKGROUND", 0);
        y79 y79Var2 = new y79("SECTION_COLOR_BACKGROUND", 1);
        y79 y79Var3 = new y79("OPTIMIZED_BACKGROUND", 2);
        a = y79Var3;
        y79 y79Var4 = new y79("DRAW_VERTICES", 3);
        b = y79Var4;
        c = new y79[]{y79Var, y79Var2, y79Var3, y79Var4};
    }

    public static y79 valueOf(String str) {
        return (y79) Enum.valueOf(y79.class, str);
    }

    public static y79[] values() {
        return (y79[]) c.clone();
    }
}
