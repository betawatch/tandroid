// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vaf extends rb5 {
    @Override // aj0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = ebf.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof gbf ? (gbf) queryLocalInterface : new cbf(iBinder);
    }

    @Override // aj0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // aj0
    public final hg4[] f() {
        return nof.b;
    }

    @Override // aj0
    public final int i() {
        return 17895000;
    }

    @Override // aj0
    public final void j(wu5 wu5Var, Set set) {
        if (set != null) {
            super.j(wu5Var, set);
        }
    }

    @Override // aj0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // aj0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // aj0
    public final boolean p() {
        return true;
    }

    @Override // aj0
    public final boolean x() {
        return true;
    }
}
