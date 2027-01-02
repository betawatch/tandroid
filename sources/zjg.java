// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zjg extends a35 {
    public final Context F;

    public zjg(ee4 ee4Var, g35 g35Var, h35 h35Var, Context context, Looper looper) {
        super(45, ee4Var, g35Var, h35Var, context, looper);
        this.F = context;
    }

    @Override // ai0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof jph ? (jph) queryLocalInterface : new jph(iBinder);
    }

    @Override // ai0
    public final int i() {
        return 12200000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // ai0
    public final boolean x() {
        return true;
    }
}
