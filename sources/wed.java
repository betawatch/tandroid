// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wed extends n35 {
    @Override // fh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof zdd ? (zdd) queryLocalInterface : new zdd(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // fh0
    public final bb4[] f() {
        return mpd.b;
    }

    @Override // fh0
    public final int i() {
        return 17895000;
    }

    @Override // fh0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // fh0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // fh0
    public final boolean p() {
        return true;
    }

    @Override // fh0
    public final boolean x() {
        return true;
    }
}
