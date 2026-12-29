// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vja {
    public static final vja a = new vja();
    public static final zd3 b;

    static {
        s36 s36Var = new s36();
        s36Var.a(uja.class, w90.a);
        s36Var.a(aka.class, x90.a);
        s36Var.a(u83.class, u90.a);
        s36Var.a(dt.class, t90.a);
        s36Var.a(el.class, s90.a);
        s36Var.a(py8.class, v90.a);
        s36Var.d = true;
        b = new zd3((Object) s36Var, (byte) 21);
    }

    public static dt a(en4 en4Var) {
        en4Var.a();
        Context context = en4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        en4Var.a();
        String str = en4Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = valueOf;
        }
        Build.MANUFACTURER.getClass();
        en4Var.a();
        py8 g = t4.g(context);
        en4Var.a();
        return new dt(str, new el(packageName, str2, valueOf, g, t4.d(context)));
    }
}
