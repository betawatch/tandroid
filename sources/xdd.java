// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xdd extends s25 {
    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof add ? (add) queryLocalInterface : new add(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // sg0
    public final ga4[] f() {
        return mod.b;
    }

    @Override // sg0
    public final int i() {
        return 17895000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // sg0
    public final boolean p() {
        return true;
    }

    @Override // sg0
    public final boolean x() {
        return true;
    }
}
