// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zka {
    public static final zka a = new zka();
    public static final pr4 b;

    static {
        v36 v36Var = new v36();
        v36Var.a(yka.class, d90.a);
        v36Var.a(ela.class, e90.a);
        v36Var.a(j93.class, b90.a);
        v36Var.a(rs.class, a90.a);
        v36Var.a(sk.class, z80.a);
        v36Var.a(zy8.class, c90.a);
        v36Var.d = true;
        b = new pr4((Object) v36Var, (byte) 10);
    }

    public static rs a(dm4 dm4Var) {
        dm4Var.a();
        Context context = dm4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        dm4Var.a();
        String str = dm4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        dm4Var.a();
        zy8 f = t4.f(context);
        dm4Var.a();
        return new rs(str, new sk(packageName, str2, valueOf, f, t4.c(context)));
    }
}
