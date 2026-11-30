// default package

import android.os.IBinder;
import android.os.IInterface;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y7d extends a15 {
    @Override // hg0
    public final IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = h8d.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.pnv.internal.IFpnvService");
        return queryLocalInterface instanceof j8d ? (j8d) queryLocalInterface : new f8d(iBinder);
    }

    @Override // hg0
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (fileDescriptor == null || strArr == null) {
            return;
        }
        super.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // hg0
    public final j94[] f() {
        return hld.b;
    }

    @Override // hg0
    public final int i() {
        return 17895000;
    }

    @Override // hg0
    public final void j(vj5 vj5Var, Set set) {
        if (set != null) {
            super.j(vj5Var, set);
        }
    }

    @Override // hg0
    public final String l() {
        return "com.google.firebase.pnv.internal.IFpnvService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.firebase.fpnv.service.START";
    }

    @Override // hg0
    public final boolean p() {
        return true;
    }

    @Override // hg0
    public final boolean x() {
        return true;
    }
}
