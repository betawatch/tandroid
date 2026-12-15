// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class xd3 {
    public static final rg3 a;

    static {
        String str;
        rg3 rg3Var;
        int i = hrb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            mf3 mf3Var = bs3.a;
            vk5 vk5Var = tp6.a;
            vk5 vk5Var2 = vk5Var.e;
            rg3Var = vk5Var;
            if (vk5Var == null) {
                rg3Var = wd3.w;
            }
        } else {
            rg3Var = wd3.w;
        }
        a = rg3Var;
    }
}
