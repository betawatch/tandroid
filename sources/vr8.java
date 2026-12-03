// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vr8 {
    public static final vr8 a;
    public static final vr8 b;
    public static final vr8 c;
    public static final /* synthetic */ vr8[] d;

    static {
        vr8 vr8Var = new vr8("DEFAULT", 0);
        a = vr8Var;
        vr8 vr8Var2 = new vr8("VERY_LOW", 1);
        b = vr8Var2;
        vr8 vr8Var3 = new vr8("HIGHEST", 2);
        c = vr8Var3;
        d = new vr8[]{vr8Var, vr8Var2, vr8Var3};
    }

    public static vr8 valueOf(String str) {
        return (vr8) Enum.valueOf(vr8.class, str);
    }

    public static vr8[] values() {
        return (vr8[]) d.clone();
    }
}
