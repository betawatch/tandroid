// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zgd extends s25 {
    public final Context F;

    public zgd(df4 df4Var, z25 z25Var, a35 a35Var, Context context, Looper looper) {
        super(45, df4Var, z25Var, a35Var, context, looper);
        this.F = context;
    }

    @Override // sg0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof qme ? (qme) queryLocalInterface : new qme(iBinder);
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
