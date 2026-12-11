// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class we9 {
    public static final we9 a;
    public static final we9 b;
    public static final /* synthetic */ we9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    we9 EF0;

    static {
        we9 we9Var = new we9("FULL_BACKGROUND", 0);
        we9 we9Var2 = new we9("SECTION_COLOR_BACKGROUND", 1);
        we9 we9Var3 = new we9("OPTIMIZED_BACKGROUND", 2);
        a = we9Var3;
        we9 we9Var4 = new we9("DRAW_VERTICES", 3);
        b = we9Var4;
        c = new we9[]{we9Var, we9Var2, we9Var3, we9Var4};
    }

    public static we9 valueOf(String str) {
        return (we9) Enum.valueOf(we9.class, str);
    }

    public static we9[] values() {
        return (we9[]) c.clone();
    }
}
