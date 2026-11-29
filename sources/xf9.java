// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xf9 {
    public static final xf9 a;
    public static final xf9 b;
    public static final xf9 c;
    public static final /* synthetic */ xf9[] d;

    static {
        xf9 xf9Var = new xf9("BY_PRICE", 0);
        a = xf9Var;
        xf9 xf9Var2 = new xf9("BY_DATE", 1);
        b = xf9Var2;
        xf9 xf9Var3 = new xf9("BY_NUMBER", 2);
        c = xf9Var3;
        d = new xf9[]{xf9Var, xf9Var2, xf9Var3};
    }

    public static xf9 valueOf(String str) {
        return (xf9) Enum.valueOf(xf9.class, str);
    }

    public static xf9[] values() {
        return (xf9[]) d.clone();
    }
}
