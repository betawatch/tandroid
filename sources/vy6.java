// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vy6 {
    public final nhf a;

    public vy6(nhf nhfVar) {
        g4h.h(nhfVar);
        this.a = nhfVar;
    }

    public final void a(mm0 mm0Var) {
        nhf nhfVar = this.a;
        try {
            cx5 cx5Var = mm0Var.a;
            kth kthVar = (kth) nhfVar;
            Parcel R = kthVar.R();
            qsf.c(R, cx5Var);
            kthVar.V(R, 18);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vy6)) {
            return false;
        }
        try {
            nhf nhfVar = this.a;
            nhf nhfVar2 = ((vy6) obj).a;
            kth kthVar = (kth) nhfVar;
            Parcel R = kthVar.R();
            qsf.c(R, nhfVar2);
            Parcel Q = kthVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            yaf.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            kth kthVar = (kth) this.a;
            Parcel Q = kthVar.Q(kthVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            yaf.j(e);
            return 0;
        }
    }
}
