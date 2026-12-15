// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yf9 {
    public static final yf9 a;
    public static final yf9 b;
    public static final /* synthetic */ yf9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    yf9 EF0;

    static {
        yf9 yf9Var = new yf9("FULL_BACKGROUND", 0);
        yf9 yf9Var2 = new yf9("SECTION_COLOR_BACKGROUND", 1);
        yf9 yf9Var3 = new yf9("OPTIMIZED_BACKGROUND", 2);
        a = yf9Var3;
        yf9 yf9Var4 = new yf9("DRAW_VERTICES", 3);
        b = yf9Var4;
        c = new yf9[]{yf9Var, yf9Var2, yf9Var3, yf9Var4};
    }

    public static yf9 valueOf(String str) {
        return (yf9) Enum.valueOf(yf9.class, str);
    }

    public static yf9[] values() {
        return (yf9[]) c.clone();
    }
}
