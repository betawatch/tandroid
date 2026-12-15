// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class xd3 {
    public static final rg3 a;

    static {
        String str;
        rg3 rg3Var;
        int i = wqb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            mf3 mf3Var = yr3.a;
            sk5 sk5Var = qp6.a;
            sk5 sk5Var2 = sk5Var.e;
            rg3Var = sk5Var;
            if (sk5Var == null) {
                rg3Var = wd3.w;
            }
        } else {
            rg3Var = wd3.w;
        }
        a = rg3Var;
    }
}
