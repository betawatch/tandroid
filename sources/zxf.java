// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zxf extends rb5 {
    public final y3b F;
    public final y3b G;
    public final y3b H;

    public zxf(sl4 sl4Var, xb5 xb5Var, yb5 yb5Var, Context context, Looper looper) {
        super(23, sl4Var, xb5Var, yb5Var, context, looper);
        this.F = new y3b(0);
        this.G = new y3b(0);
        this.H = new y3b(0);
    }

    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof edh ? (edh) queryLocalInterface : new edh(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // aj0
    public final hg4[] f() {
        return svf.a;
    }

    @Override // aj0
    public final int i() {
        return 11717000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // aj0
    public final void t(int i) {
        super.t(i);
        synchronized (this.F) {
            this.F.clear();
        }
        synchronized (this.G) {
            this.G.clear();
        }
        synchronized (this.H) {
            this.H.clear();
        }
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
