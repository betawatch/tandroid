// default package

import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z80 implements sy7 {
    public static final z80 a = new z80();
    public static final ce4 b = ce4.c("appId");
    public static final ce4 c = ce4.c("deviceModel");
    public static final ce4 d = ce4.c("sessionSdkVersion");
    public static final ce4 e = ce4.c("osVersion");
    public static final ce4 f = ce4.c("logEnvironment");
    public static final ce4 g = ce4.c("androidAppInfo");

    @Override // x54
    public final void a(Object obj, Object obj2) {
        qs qsVar = (qs) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, qsVar.a);
        ty7Var.a(c, Build.MODEL);
        ty7Var.a(d, "3.0.8");
        ty7Var.a(e, Build.VERSION.RELEASE);
        ty7Var.a(f, wj6.b);
        ty7Var.a(g, qsVar.b);
    }
}
