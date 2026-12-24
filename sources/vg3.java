// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class vg3 {
    public static final kk3 a;

    static {
        String str;
        kk3 kk3Var;
        int i = n1c.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            mi3 mi3Var = xv3.a;
            wq5 wq5Var = mw6.a;
            wq5 wq5Var2 = wq5Var.e;
            kk3Var = wq5Var;
            if (wq5Var == null) {
                kk3Var = ug3.w;
            }
        } else {
            kk3Var = ug3.w;
        }
        a = kk3Var;
    }
}
