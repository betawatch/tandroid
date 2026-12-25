// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zsd extends vb5 {
    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return queryLocalInterface instanceof jud ? (jud) queryLocalInterface : new jud(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", (byte) 1);
    }

    @Override // dj0
    public final ng4[] f() {
        return m5e.c;
    }

    @Override // dj0
    public final int i() {
        return 253600000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // dj0
    public final boolean p() {
        return true;
    }
}
