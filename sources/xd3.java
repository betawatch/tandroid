// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class xd3 {
    public static final rg3 a;

    static {
        String str;
        rg3 rg3Var;
        int i = jrb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            mf3 mf3Var = bs3.a;
            xk5 xk5Var = vp6.a;
            xk5 xk5Var2 = xk5Var.e;
            rg3Var = xk5Var;
            if (xk5Var == null) {
                rg3Var = wd3.w;
            }
        } else {
            rg3Var = wd3.w;
        }
        a = rg3Var;
    }
}
