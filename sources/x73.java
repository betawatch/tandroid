// default package

import android.content.Context;
import android.content.pm.PackageInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x73 {
    public Context a;

    public final y73 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        y73 y73Var = new y73();
        y73Var.a = xr3.a(nmd.a);
        ad3 ad3Var = new ad3((Object) context, (byte) 16);
        y73Var.b = ad3Var;
        byte b = 10;
        y73Var.c = xr3.a(new et4(ad3Var, new d43(ad3Var, (byte) 0), b));
        ad3 ad3Var2 = y73Var.b;
        y73Var.d = new sg9((Object) ad3Var2, (byte) 5);
        u39 a = xr3.a(new et4((Object) y73Var.d, (Object) xr3.a(new d43(ad3Var2, (byte) 1)), (byte) 26));
        y73Var.e = a;
        lff lffVar = new lff((byte) 25);
        ad3 ad3Var3 = y73Var.b;
        ou9 ou9Var = new ou9((Object) ad3Var3, (Object) a, (Object) lffVar, (byte) 3);
        u39 u39Var = y73Var.a;
        u39 u39Var2 = y73Var.c;
        y73Var.f = xr3.a(new ou9(new vn2(u39Var, u39Var2, ou9Var, a, a, (byte) 4), new j5c(ad3Var3, u39Var2, a, ou9Var, u39Var, a, a), new z6d(u39Var, a, ou9Var, a, (byte) 19), b));
        return y73Var;
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }
}
