// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class y01 {
    public static final y01 a;
    public static final y01 b;
    public static final y01 c;
    public static final /* synthetic */ y01[] d;

    static {
        y01 y01Var = new y01("SUSPEND", 0);
        a = y01Var;
        y01 y01Var2 = new y01("DROP_OLDEST", 1);
        b = y01Var2;
        y01 y01Var3 = new y01("DROP_LATEST", 2);
        c = y01Var3;
        d = new y01[]{y01Var, y01Var2, y01Var3};
    }

    public static y01 valueOf(String str) {
        return (y01) Enum.valueOf(y01.class, str);
    }

    public static y01[] values() {
        return (y01[]) d.clone();
    }
}
