// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wt9 {
    public static final wt9 a;
    public static final wt9 b;
    public static final /* synthetic */ wt9[] c;

    static {
        wt9 wt9Var = new wt9("FRONT", 0);
        a = wt9Var;
        wt9 wt9Var2 = new wt9("BACK", 1);
        b = wt9Var2;
        c = new wt9[]{wt9Var, wt9Var2};
    }

    public static wt9 valueOf(String str) {
        return (wt9) Enum.valueOf(wt9.class, str);
    }

    public static wt9[] values() {
        return (wt9[]) c.clone();
    }
}
