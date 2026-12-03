// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ved extends o35 {
    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof ydd ? (ydd) queryLocalInterface : new ydd(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // gh0
    public final bb4[] f() {
        return lpd.b;
    }

    @Override // gh0
    public final int i() {
        return 17895000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // gh0
    public final boolean p() {
        return true;
    }

    @Override // gh0
    public final boolean x() {
        return true;
    }
}
