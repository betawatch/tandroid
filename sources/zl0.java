// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zl0 implements uz6 {
    public Context a;

    public zl0(Context context) {
        this.a = context.getApplicationContext();
    }

    public final xa3 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        xa3 xa3Var = new xa3();
        xa3Var.a = lw3.a(s0e.a);
        v9 v9Var = new v9(context);
        xa3Var.b = v9Var;
        xa3Var.c = lw3.a(new yi4(v9Var, new a73(v9Var, (byte) 0), (byte) 14));
        v9 v9Var2 = xa3Var.b;
        xa3Var.d = new ap8(v9Var2, (byte) 15);
        byte b = 26;
        nd9 a = lw3.a(new yi4(xa3Var.d, lw3.a(new a73(v9Var2, (byte) 1)), b));
        xa3Var.e = a;
        mqf mqfVar = new mqf(b);
        v9 v9Var3 = xa3Var.b;
        xg8 xg8Var = new xg8(v9Var3, a, mqfVar, false, (byte) 9);
        nd9 nd9Var = xa3Var.a;
        nd9 nd9Var2 = xa3Var.c;
        xa3Var.f = lw3.a(new xg8(new pq2(nd9Var, nd9Var2, xg8Var, a, a, (byte) 4), new ov2(v9Var3, nd9Var2, a, xg8Var, nd9Var, a, a), new qqa(nd9Var, a, xg8Var, a, (byte) 21), false, (byte) 17));
        return xa3Var;
    }

    @Override // uz6
    public final vz6 b(fr frVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && ((context = this.a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new xr5().b(frVar);
        }
        int h = lt7.h(((gx4) frVar.c).t);
        b2e.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(swc.M(h)));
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
