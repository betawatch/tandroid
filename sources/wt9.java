// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wt9 {
    public static final wt9 a;
    public static final wt9 b;
    public static final wt9 c;
    public static final /* synthetic */ wt9[] d;

    static {
        wt9 wt9Var = new wt9("HIGH", 0);
        a = wt9Var;
        wt9 wt9Var2 = new wt9("MEDIUM", 1);
        b = wt9Var2;
        wt9 wt9Var3 = new wt9("LOW", 2);
        c = wt9Var3;
        d = new wt9[]{wt9Var, wt9Var2, wt9Var3};
    }

    public static wt9 valueOf(String str) {
        return (wt9) Enum.valueOf(wt9.class, str);
    }

    public static wt9[] values() {
        return (wt9[]) d.clone();
    }
}
