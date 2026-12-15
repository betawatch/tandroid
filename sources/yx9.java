// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yx9 {
    public static final yx9 a;
    public static final yx9 b;
    public static final /* synthetic */ yx9[] c;

    static {
        yx9 yx9Var = new yx9("FRONT", 0);
        a = yx9Var;
        yx9 yx9Var2 = new yx9("BACK", 1);
        b = yx9Var2;
        c = new yx9[]{yx9Var, yx9Var2};
    }

    public static yx9 valueOf(String str) {
        return (yx9) Enum.valueOf(yx9.class, str);
    }

    public static yx9[] values() {
        return (yx9[]) c.clone();
    }
}
