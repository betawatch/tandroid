// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wki extends w45 {
    @Override // bi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
        return queryLocalInterface instanceof vpi ? (vpi) queryLocalInterface : new vpi(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    @Override // bi0
    public final sa4[] f() {
        return new sa4[]{zrg.b, zrg.a};
    }

    @Override // bi0
    public final Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putString("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.regular.START");
        return bundle;
    }

    @Override // bi0
    public final int i() {
        return 13000000;
    }

    @Override // bi0
    public final String l() {
        return "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
    }

    @Override // bi0
    public final String n() {
        return "com.google.android.gms.fido.fido2.regular.START";
    }

    @Override // bi0
    public final boolean x() {
        return true;
    }
}
