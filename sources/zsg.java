// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zsg extends q75 {
    @Override // hi0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof bzg ? (bzg) queryLocalInterface : new bzg(iBinder);
    }

    @Override // hi0
    public final tc4[] f() {
        return qqg.b;
    }

    @Override // hi0
    public final int i() {
        return 261200000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
