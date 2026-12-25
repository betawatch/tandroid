// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zxd extends vb5 {
    public final Context F;

    public zxd(yl4 yl4Var, bc5 bc5Var, cc5 cc5Var, Context context, Looper looper) {
        super(45, yl4Var, bc5Var, cc5Var, context, looper);
        this.F = context;
    }

    @Override // dj0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof m3f ? (m3f) queryLocalInterface : new m3f(iBinder);
    }

    @Override // dj0
    public final int i() {
        return 12200000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
