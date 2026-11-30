// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vfd extends v15 {
    public final Context F;

    public vfd(ie4 ie4Var, b25 b25Var, c25 c25Var, Context context, Looper looper) {
        super(45, ie4Var, b25Var, c25Var, context, looper);
        this.F = context;
    }

    @Override // hg0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof nle ? (nle) queryLocalInterface : new nle(iBinder);
    }

    @Override // hg0
    public final int i() {
        return 12200000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // hg0
    public final boolean x() {
        return true;
    }
}
