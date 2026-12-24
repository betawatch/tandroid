// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vz9 {
    public static final vz9 a;
    public static final vz9 b;
    public static final /* synthetic */ vz9[] c;

    static {
        vz9 vz9Var = new vz9("FRONT", 0);
        a = vz9Var;
        vz9 vz9Var2 = new vz9("BACK", 1);
        b = vz9Var2;
        c = new vz9[]{vz9Var, vz9Var2};
    }

    public static vz9 valueOf(String str) {
        return (vz9) Enum.valueOf(vz9.class, str);
    }

    public static vz9[] values() {
        return (vz9[]) c.clone();
    }
}
