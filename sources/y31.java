// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y31 {
    public static final y31 a;
    public static final y31 b;
    public static final y31 c;
    public static final /* synthetic */ y31[] d;

    static {
        y31 y31Var = new y31("SUSPEND", 0);
        a = y31Var;
        y31 y31Var2 = new y31("DROP_OLDEST", 1);
        b = y31Var2;
        y31 y31Var3 = new y31("DROP_LATEST", 2);
        c = y31Var3;
        d = new y31[]{y31Var, y31Var2, y31Var3};
    }

    public static y31 valueOf(String str) {
        return (y31) Enum.valueOf(y31.class, str);
    }

    public static y31[] values() {
        return (y31[]) d.clone();
    }
}
