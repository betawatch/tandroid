// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ygh extends sb5 {
    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof pjf ? (pjf) queryLocalInterface : new pjf(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // aj0
    public final ig4[] f() {
        return oqf.e;
    }

    @Override // aj0
    public final int i() {
        return 12451000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
