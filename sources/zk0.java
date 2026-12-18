// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zk0 implements yy6 {
    public Context a;

    public zk0(Context context) {
        this.a = context.getApplicationContext();
    }

    public final v93 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        v93 v93Var = new v93();
        v93Var.a = gv3.a(fzd.a);
        v9 v9Var = new v9(context);
        v93Var.b = v9Var;
        v93Var.c = gv3.a(new bb4(v9Var, new y53(v9Var, (byte) 0), (byte) 15));
        v9 v9Var2 = v93Var.b;
        v93Var.d = new pf9((Object) v9Var2, (byte) 7);
        uc9 a = gv3.a(new lu4((Object) v93Var.d, (Object) gv3.a(new y53(v9Var2, (byte) 1)), (byte) 29));
        v93Var.e = a;
        ipf ipfVar = new ipf((byte) 26);
        v9 v9Var3 = v93Var.b;
        e29 e29Var = new e29(v9Var3, a, ipfVar, false, (byte) 8);
        uc9 uc9Var = v93Var.a;
        uc9 uc9Var2 = v93Var.c;
        v93Var.f = gv3.a(new e29(new pp2(uc9Var, uc9Var2, e29Var, a, a, (byte) 4), new igc(v9Var3, uc9Var2, a, e29Var, uc9Var, a, a), new zpa(uc9Var, a, e29Var, a, (byte) 21), false, (byte) 16));
        return v93Var;
    }

    @Override // yy6
    public final zy6 b(fq fqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && ((context = this.a) == null || i < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new uq5().b(fqVar);
        }
        int h = ns7.h(((ew4) fqVar.c).t);
        v0e.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(ovc.M(h)));
        ty tyVar = new ty(new sy(h, (byte) 0), new sy(h, (byte) 1));
        tyVar.b = true;
        return tyVar.b(fqVar);
    }

    public final PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public /* synthetic */ zk0(Context context, boolean z) {
        this.a = context;
    }
}
