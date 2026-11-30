// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
