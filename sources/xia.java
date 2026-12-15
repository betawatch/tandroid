// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xia {
    public static final xia a = new xia();
    public static final ul4 b;

    static {
        f36 f36Var = new f36();
        f36Var.a(wia.class, d90.a);
        f36Var.a(cja.class, e90.a);
        f36Var.a(o93.class, b90.a);
        f36Var.a(rs.class, a90.a);
        f36Var.a(sk.class, z80.a);
        f36Var.a(dx8.class, c90.a);
        f36Var.d = true;
        b = new ul4((Object) f36Var, (byte) 12);
    }

    public static rs a(gm4 gm4Var) {
        gm4Var.a();
        Context context = gm4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        gm4Var.a();
        String str = gm4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        gm4Var.a();
        dx8 g = t4.g(context);
        gm4Var.a();
        return new rs(str, new sk(packageName, str2, valueOf, g, t4.d(context)));
    }
}
