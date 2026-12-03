// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xhd extends m35 {
    public final Context F;

    public xhd(yf4 yf4Var, t35 t35Var, u35 u35Var, Context context, Looper looper) {
        super(45, yf4Var, t35Var, u35Var, context, looper);
        this.F = context;
    }

    @Override // fh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof one ? (one) queryLocalInterface : new one(iBinder);
    }

    @Override // fh0
    public final int i() {
        return 12200000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // fh0
    public final boolean x() {
        return true;
    }
}
