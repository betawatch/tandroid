// default package

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wtd extends oa5 {
    @Override // di0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return queryLocalInterface instanceof xsd ? (xsd) queryLocalInterface : new xsd(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", (byte) 1);
    }

    @Override // di0
    public final lf4[] f() {
        return g4e.b;
    }

    @Override // di0
    public final int i() {
        return 17895000;
    }

    @Override // di0
    public final String l() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // di0
    public final String n() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // di0
    public final boolean p() {
        return true;
    }

    @Override // di0
    public final boolean x() {
        return true;
    }
}
