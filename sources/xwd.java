// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xwd extends v15 {
    public final npa F;
    public final npa G;
    public final npa H;

    public xwd(ie4 ie4Var, b25 b25Var, c25 c25Var, Context context, Looper looper) {
        super(23, ie4Var, b25Var, c25Var, context, looper);
        this.F = new npa(0);
        this.G = new npa(0);
        this.H = new npa(0);
    }

    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof fcf ? (fcf) queryLocalInterface : new fcf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // hg0
    public final l94[] f() {
        return aud.a;
    }

    @Override // hg0
    public final int i() {
        return 11717000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // hg0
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

    @Override // hg0
    public final boolean x() {
        return true;
    }
}
