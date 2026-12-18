// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zm9 {
    public static final zm9 a;
    public static final zm9 b;
    public static final /* synthetic */ zm9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    zm9 EF0;

    static {
        zm9 zm9Var = new zm9("FULL_BACKGROUND", 0);
        zm9 zm9Var2 = new zm9("SECTION_COLOR_BACKGROUND", 1);
        zm9 zm9Var3 = new zm9("OPTIMIZED_BACKGROUND", 2);
        a = zm9Var3;
        zm9 zm9Var4 = new zm9("DRAW_VERTICES", 3);
        b = zm9Var4;
        c = new zm9[]{zm9Var, zm9Var2, zm9Var3, zm9Var4};
    }

    public static zm9 valueOf(String str) {
        return (zm9) Enum.valueOf(zm9.class, str);
    }

    public static zm9[] values() {
        return (zm9[]) c.clone();
    }
}
