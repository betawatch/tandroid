// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x0h extends a35 {
    public final cka F;
    public final cka G;
    public final cka H;

    public x0h(ee4 ee4Var, g35 g35Var, h35 h35Var, Context context, Looper looper) {
        super(23, ee4Var, g35Var, h35Var, context, looper);
        this.F = new cka(0);
        this.G = new cka(0);
        this.H = new cka(0);
    }

    @Override // ai0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof agi ? (agi) queryLocalInterface : new agi(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // ai0
    public final a94[] f() {
        return pyg.a;
    }

    @Override // ai0
    public final int i() {
        return 11717000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // ai0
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

    @Override // ai0
    public final boolean x() {
        return true;
    }
}
