// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class wr8 {
    public static final wr8 a;
    public static final wr8 b;
    public static final wr8 c;
    public static final /* synthetic */ wr8[] d;

    static {
        wr8 wr8Var = new wr8("DEFAULT", 0);
        a = wr8Var;
        wr8 wr8Var2 = new wr8("VERY_LOW", 1);
        b = wr8Var2;
        wr8 wr8Var3 = new wr8("HIGHEST", 2);
        c = wr8Var3;
        d = new wr8[]{wr8Var, wr8Var2, wr8Var3};
    }

    public static wr8 valueOf(String str) {
        return (wr8) Enum.valueOf(wr8.class, str);
    }

    public static wr8[] values() {
        return (wr8[]) d.clone();
    }
}
