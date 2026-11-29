// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z7f extends w15 {
    @Override // ih0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof p6e ? (p6e) queryLocalInterface : new p6e(iBinder);
    }

    @Override // ih0
    public final da4[] f() {
        return qmd.c;
    }

    @Override // ih0
    public final int i() {
        return 17895000;
    }

    @Override // ih0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // ih0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // ih0
    public final boolean p() {
        return true;
    }

    @Override // ih0
    public final boolean x() {
        return false;
    }
}
