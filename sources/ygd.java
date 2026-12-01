// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ygd extends t25 {
    public final Context F;

    public ygd(ef4 ef4Var, a35 a35Var, b35 b35Var, Context context, Looper looper) {
        super(45, ef4Var, a35Var, b35Var, context, looper);
        this.F = context;
    }

    @Override // sg0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof pme ? (pme) queryLocalInterface : new pme(iBinder);
    }

    @Override // sg0
    public final int i() {
        return 12200000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // sg0
    public final boolean x() {
        return true;
    }
}
