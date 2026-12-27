// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yyf extends sb5 {
    @Override // aj0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof z4g ? (z4g) queryLocalInterface : new z4g(iBinder);
    }

    @Override // aj0
    public final ig4[] f() {
        return pwf.b;
    }

    @Override // aj0
    public final int i() {
        return 261200000;
    }

    @Override // aj0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
