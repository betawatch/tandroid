// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zl0 implements j07 {
    public Context a;

    public zl0(Context context) {
        this.a = context.getApplicationContext();
    }

    public final za3 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        za3 za3Var = new za3();
        za3Var.a = nw3.a(t1e.a);
        v9 v9Var = new v9(context);
        za3Var.b = v9Var;
        za3Var.c = nw3.a(new aj4(v9Var, new c73(v9Var, (byte) 0), (byte) 14));
        v9 v9Var2 = za3Var.b;
        za3Var.d = new zp8(v9Var2, (byte) 15);
        byte b = 26;
        me9 a = nw3.a(new aj4(za3Var.d, nw3.a(new c73(v9Var2, (byte) 1)), b));
        za3Var.e = a;
        vrf vrfVar = new vrf(b);
        v9 v9Var3 = za3Var.b;
        xh8 xh8Var = new xh8(v9Var3, a, vrfVar, false, (byte) 9);
        me9 me9Var = za3Var.a;
        me9 me9Var2 = za3Var.c;
        za3Var.f = nw3.a(new xh8(new rq2(me9Var, me9Var2, xh8Var, a, a, (byte) 4), new qv2(v9Var3, me9Var2, a, xh8Var, me9Var, a, a), new qra(me9Var, a, xh8Var, a, (byte) 21), false, (byte) 17));
        return za3Var;
    }

    @Override // j07
    public final k07 b(fr frVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && ((context = this.a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new bs5().b(frVar);
        }
        int h = zt7.h(((ix4) frVar.c).t);
        j3e.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(ayc.M(h)));
        tz tzVar = new tz(new sz(h, (byte) 0), new sz(h, (byte) 1));
        tzVar.b = true;
        return tzVar.b(frVar);
    }

    public final PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public /* synthetic */ zl0(Context context, boolean z) {
        this.a = context;
    }
}
