// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vv5 {
    public static final vv5 a;
    public static final vv5 b;
    public static final /* synthetic */ vv5[] c;

    static {
        vv5 vv5Var = new vv5("BACK", 0);
        a = vv5Var;
        vv5 vv5Var2 = new vv5("MENU", 1);
        b = vv5Var2;
        c = new vv5[]{vv5Var, vv5Var2};
    }

    public static vv5 valueOf(String str) {
        return (vv5) Enum.valueOf(vv5.class, str);
    }

    public static vv5[] values() {
        return (vv5[]) c.clone();
    }
}
