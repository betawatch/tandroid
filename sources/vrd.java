// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vrd extends vb5 {
    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = esd.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof gsd ? (gsd) queryLocalInterface : new csd(iBinder);
    }

    @Override // dj0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // dj0
    public final ng4[] f() {
        return j5e.b;
    }

    @Override // dj0
    public final int i() {
        return 17895000;
    }

    @Override // dj0
    public final void j(dv5 dv5Var, Set set) {
        if (set != null) {
            super.j(dv5Var, set);
        }
    }

    @Override // dj0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // dj0
    public final boolean p() {
        return true;
    }

    @Override // dj0
    public final boolean x() {
        return true;
    }
}
