// default package

import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z80 implements gz7 {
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
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, skVar.a);
        hz7Var.a(c, skVar.b);
        hz7Var.a(d, skVar.c);
        hz7Var.a(e, Build.MANUFACTURER);
        hz7Var.a(f, skVar.d);
        hz7Var.a(g, skVar.e);
    }
}
