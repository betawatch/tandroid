// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vpg extends p75 {
    public final wta F;
    public final wta G;
    public final wta H;

    public vpg(ai4 ai4Var, w75 w75Var, x75 x75Var, Context context, Looper looper) {
        super(23, ai4Var, w75Var, x75Var, context, looper);
        this.F = new wta(0);
        this.G = new wta(0);
        this.H = new wta(0);
    }

    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof b5i ? (b5i) queryLocalInterface : new b5i(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // hi0
    public final sc4[] f() {
        return ong.a;
    }

    @Override // hi0
    public final int i() {
        return 11717000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // hi0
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

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
