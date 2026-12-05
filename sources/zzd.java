// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zzd extends w35 {
    @Override // gh0
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return queryLocalInterface instanceof a6e ? (a6e) queryLocalInterface : new a6e(iBinder);
    }

    @Override // gh0
    public final ab4[] f() {
        return exd.b;
    }

    @Override // gh0
    public final int i() {
        return 261200000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
