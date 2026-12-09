// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vdf extends h55 {
    @Override // qh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof lce ? (lce) queryLocalInterface : new lce(iBinder);
    }

    @Override // qh0
    public final ib4[] f() {
        return tsd.c;
    }

    @Override // qh0
    public final int i() {
        return 17895000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // qh0
    public final boolean p() {
        return true;
    }

    @Override // qh0
    public final boolean x() {
        return false;
    }
}
