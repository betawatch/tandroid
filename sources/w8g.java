// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w8g extends p75 {
    public final Context F;

    public w8g(ai4 ai4Var, w75 w75Var, x75 x75Var, Context context, Looper looper) {
        super(45, ai4Var, w75Var, x75Var, context, looper);
        this.F = context;
    }

    @Override // hi0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof ieh ? (ieh) queryLocalInterface : new ieh(iBinder);
    }

    @Override // hi0
    public final int i() {
        return 12200000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
