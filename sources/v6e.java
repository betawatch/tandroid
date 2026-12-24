// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class v6e extends k65 {
    public final nxa F;
    public final nxa G;
    public final nxa H;

    public v6e(eh4 eh4Var, q65 q65Var, r65 r65Var, Context context, Looper looper) {
        super(23, eh4Var, q65Var, r65Var, context, looper);
        this.F = new nxa(0);
        this.G = new nxa(0);
        this.H = new nxa(0);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof cmf ? (cmf) queryLocalInterface : new cmf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // rh0
    public final vb4[] f() {
        return w3e.a;
    }

    @Override // rh0
    public final int i() {
        return 11717000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // rh0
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

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
