// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class xa3 {
    public static final me3 a;

    static {
        String str;
        me3 me3Var;
        int i = web.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            oc3 oc3Var = sp3.a;
            dg5 dg5Var = xk6.a;
            dg5 dg5Var2 = dg5Var.e;
            me3Var = dg5Var;
            if (dg5Var == null) {
                me3Var = wa3.w;
            }
        } else {
            me3Var = wa3.w;
        }
        a = me3Var;
    }
}
