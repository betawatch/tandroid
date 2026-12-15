// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vr6 {
    public final bld a;

    public vr6(bld bldVar) {
        j7f.h(bldVar);
        this.a = bldVar;
    }

    public final void a(el0 el0Var) {
        bld bldVar = this.a;
        try {
            jr5 jr5Var = el0Var.a;
            hxf hxfVar = (hxf) bldVar;
            Parcel R = hxfVar.R();
            jwd.c(R, jr5Var);
            hxfVar.V(R, 18);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vr6)) {
            return false;
        }
        try {
            bld bldVar = this.a;
            bld bldVar2 = ((vr6) obj).a;
            hxf hxfVar = (hxf) bldVar;
            Parcel R = hxfVar.R();
            jwd.c(R, bldVar2);
            Parcel Q = hxfVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            xad.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            hxf hxfVar = (hxf) this.a;
            Parcel Q = hxfVar.Q(hxfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            xad.g(e);
            return 0;
        }
    }
}
