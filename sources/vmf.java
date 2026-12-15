// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vmf extends w55 {
    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
        return queryLocalInterface instanceof wrf ? (wrf) queryLocalInterface : new wrf(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    @Override // rh0
    public final vb4[] f() {
        return new vb4[]{ntd.b, ntd.a};
    }

    @Override // rh0
    public final Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putString("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.regular.START");
        return bundle;
    }

    @Override // rh0
    public final int i() {
        return 13000000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.fido.fido2.regular.START";
    }

    @Override // rh0
    public final boolean x() {
        return true;
    }
}
