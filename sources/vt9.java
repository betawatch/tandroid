// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vt9 {
    public static final vt9 a;
    public static final vt9 b;
    public static final /* synthetic */ vt9[] c;

    static {
        vt9 vt9Var = new vt9("FRONT", 0);
        a = vt9Var;
        vt9 vt9Var2 = new vt9("BACK", 1);
        b = vt9Var2;
        c = new vt9[]{vt9Var, vt9Var2};
    }

    public static vt9 valueOf(String str) {
        return (vt9) Enum.valueOf(vt9.class, str);
    }

    public static vt9[] values() {
        return (vt9[]) c.clone();
    }
}
