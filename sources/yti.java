// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yti extends a35 {
    @Override // ai0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return queryLocalInterface instanceof oph ? (oph) queryLocalInterface : new oph(iBinder);
    }

    @Override // ai0
    public final a94[] f() {
        return trg.b;
    }

    @Override // ai0
    public final int i() {
        return 12451000;
    }

    @Override // ai0
    public final String l() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // ai0
    public final String n() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // ai0
    public final boolean x() {
        return true;
    }
}
