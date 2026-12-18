// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xy3 {
    public static final xy3 a;
    public static final xy3 b;
    public static final xy3 c;
    public static final /* synthetic */ xy3[] d;

    static {
        xy3 xy3Var = new xy3("NONE", 0);
        a = xy3Var;
        xy3 xy3Var2 = new xy3("VERTICAL", 1);
        b = xy3Var2;
        xy3 xy3Var3 = new xy3("FULL", 2);
        c = xy3Var3;
        d = new xy3[]{xy3Var, xy3Var2, xy3Var3};
    }

    public static xy3 valueOf(String str) {
        return (xy3) Enum.valueOf(xy3.class, str);
    }

    public static xy3[] values() {
        return (xy3[]) d.clone();
    }
}
