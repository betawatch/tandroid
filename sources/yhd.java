// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class yhd extends n35 {
    public final Context F;

    public yhd(zf4 zf4Var, u35 u35Var, v35 v35Var, Context context, Looper looper) {
        super(45, zf4Var, u35Var, v35Var, context, looper);
        this.F = context;
    }

    @Override // fh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof pne ? (pne) queryLocalInterface : new pne(iBinder);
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
