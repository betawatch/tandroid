// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xld extends w55 {
    public final Context F;

    public xld(eh4 eh4Var, d65 d65Var, e65 e65Var, Context context, Looper looper) {
        super(45, eh4Var, d65Var, e65Var, context, looper);
        this.F = context;
    }

    @Override // rh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof nre ? (nre) queryLocalInterface : new nre(iBinder);
    }

    @Override // rh0
    public final int i() {
        return 12200000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
