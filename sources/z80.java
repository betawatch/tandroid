// default package

import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z80 implements cz7 {
    public static final z80 a = new z80();
    public static final pe4 b = pe4.c("packageName");
    public static final pe4 c = pe4.c("versionName");
    public static final pe4 d = pe4.c("appBuildVersion");
    public static final pe4 e = pe4.c("deviceManufacturer");
    public static final pe4 f = pe4.c("currentProcessDetails");
    public static final pe4 g = pe4.c("appProcessDetails");

    @Override // j64
    public final void a(Object obj, Object obj2) {
        sk skVar = (sk) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, skVar.a);
        dz7Var.a(c, skVar.b);
        dz7Var.a(d, skVar.c);
        dz7Var.a(e, Build.MANUFACTURER);
        dz7Var.a(f, skVar.d);
        dz7Var.a(g, skVar.e);
    }
}
