// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zpf extends oa5 {
    @Override // di0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        iBinder.getClass();
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        return queryLocalInterface instanceof qoe ? (qoe) queryLocalInterface : new qoe(iBinder);
    }

    @Override // di0
    public final lf4[] f() {
        return z4e.c;
    }

    @Override // di0
    public final int i() {
        return 17895000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.recaptchabase.service.START";
    }

    @Override // di0
    public final boolean p() {
        return true;
    }

    @Override // di0
    public final boolean x() {
        return false;
    }
}
