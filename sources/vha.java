// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vha {
    public static final vha a = new vha();
    public static final wr3 b;

    static {
        l26 l26Var = new l26();
        l26Var.a(uha.class, c90.a);
        l26Var.a(aia.class, d90.a);
        l26Var.a(c93.class, a90.a);
        l26Var.a(qs.class, z80.a);
        l26Var.a(sk.class, y80.a);
        l26Var.a(nw8.class, b90.a);
        l26Var.d = true;
        b = new wr3((Object) l26Var, (byte) 13);
    }

    public static qs a(sl4 sl4Var) {
        sl4Var.a();
        Context context = sl4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        sl4Var.a();
        String str = sl4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        sl4Var.a();
        nw8 g = t4.g(context);
        sl4Var.a();
        return new qs(str, new sk(packageName, str2, valueOf, g, t4.d(context)));
    }
}
