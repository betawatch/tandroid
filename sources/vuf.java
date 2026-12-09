// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vuf extends h55 {
    @Override // qh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof hqe ? (hqe) queryLocalInterface : new hqe(iBinder);
    }

    @Override // qh0
    public final ib4[] f() {
        return esd.b;
    }

    @Override // qh0
    public final int i() {
        return 12451000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // qh0
    public final boolean x() {
        return true;
    }
}
