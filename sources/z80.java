// default package

import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z80 implements iz7 {
    public static final z80 a = new z80();
    public static final se4 b = se4.c("packageName");
    public static final se4 c = se4.c("versionName");
    public static final se4 d = se4.c("appBuildVersion");
    public static final se4 e = se4.c("deviceManufacturer");
    public static final se4 f = se4.c("currentProcessDetails");
    public static final se4 g = se4.c("appProcessDetails");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        sk skVar = (sk) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, skVar.a);
        jz7Var.a(c, skVar.b);
        jz7Var.a(d, skVar.c);
        jz7Var.a(e, Build.MANUFACTURER);
        jz7Var.a(f, skVar.d);
        jz7Var.a(g, skVar.e);
    }
}
