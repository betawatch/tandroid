// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wcf extends w35 {
    @Override // gh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof nbe ? (nbe) queryLocalInterface : new nbe(iBinder);
    }

    @Override // gh0
    public final ab4[] f() {
        return wrd.c;
    }

    @Override // gh0
    public final int i() {
        return 17895000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // gh0
    public final boolean p() {
        return true;
    }

    @Override // gh0
    public final boolean x() {
        return false;
    }
}
