// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zh9 {
    public static final zh9 a;
    public static final zh9 b;
    public static final /* synthetic */ zh9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    zh9 EF0;

    static {
        zh9 zh9Var = new zh9("FULL_BACKGROUND", 0);
        zh9 zh9Var2 = new zh9("SECTION_COLOR_BACKGROUND", 1);
        zh9 zh9Var3 = new zh9("OPTIMIZED_BACKGROUND", 2);
        a = zh9Var3;
        zh9 zh9Var4 = new zh9("DRAW_VERTICES", 3);
        b = zh9Var4;
        c = new zh9[]{zh9Var, zh9Var2, zh9Var3, zh9Var4};
    }

    public static zh9 valueOf(String str) {
        return (zh9) Enum.valueOf(zh9.class, str);
    }

    public static zh9[] values() {
        return (zh9[]) c.clone();
    }
}
