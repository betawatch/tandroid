// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class wcd extends o35 {
    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
        return queryLocalInterface instanceof ged ? (ged) queryLocalInterface : new ged(iBinder, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService", (byte) 1);
    }

    @Override // gh0
    public final bb4[] f() {
        return kpd.c;
    }

    @Override // gh0
    public final int i() {
        return 253600000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.common.telemetry.notification.service.START";
    }

    @Override // gh0
    public final boolean p() {
        return true;
    }
}
