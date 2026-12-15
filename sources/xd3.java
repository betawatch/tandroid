// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class xd3 {
    public static final rg3 a;

    static {
        String str;
        rg3 rg3Var;
        int i = drb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            mf3 mf3Var = as3.a;
            uk5 uk5Var = sp6.a;
            uk5 uk5Var2 = uk5Var.e;
            rg3Var = uk5Var;
            if (uk5Var == null) {
                rg3Var = wd3.w;
            }
        } else {
            rg3Var = wd3.w;
        }
        a = rg3Var;
    }
}
