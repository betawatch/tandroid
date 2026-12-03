// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xhd extends o35 {
    public final Context F;

    public xhd(ag4 ag4Var, v35 v35Var, w35 w35Var, Context context, Looper looper) {
        super(45, ag4Var, v35Var, w35Var, context, looper);
        this.F = context;
    }

    @Override // gh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof one ? (one) queryLocalInterface : new one(iBinder);
    }

    @Override // gh0
    public final int i() {
        return 12200000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
