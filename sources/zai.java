// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zai extends q75 {
    @Override // hi0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof qdg ? (qdg) queryLocalInterface : new qdg(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override // hi0
    public final tc4[] f() {
        return pkg.e;
    }

    @Override // hi0
    public final int i() {
        return 12451000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
