// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y2e extends w55 {
    public final iva F;
    public final iva G;
    public final iva H;

    public y2e(eh4 eh4Var, d65 d65Var, e65 e65Var, Context context, Looper looper) {
        super(23, eh4Var, d65Var, e65Var, context, looper);
        this.F = new iva(0);
        this.G = new iva(0);
        this.H = new iva(0);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof fif ? (fif) queryLocalInterface : new fif(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // rh0
    public final vb4[] f() {
        return c0e.a;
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
