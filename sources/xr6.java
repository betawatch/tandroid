// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xr6 {
    public final t7g a;

    public xr6(t7g t7gVar) {
        dvh.h(t7gVar);
        this.a = t7gVar;
    }

    public final void a(pp6 pp6Var) {
        t7g t7gVar = this.a;
        try {
            nr5 nr5Var = (nr5) pp6Var.b;
            rji rjiVar = (rji) t7gVar;
            Parcel R = rjiVar.R();
            yig.c(R, nr5Var);
            rjiVar.V(R, 18);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xr6)) {
            return false;
        }
        try {
            t7g t7gVar = this.a;
            t7g t7gVar2 = ((xr6) obj).a;
            rji rjiVar = (rji) t7gVar;
            Parcel R = rjiVar.R();
            yig.c(R, t7gVar2);
            Parcel Q = rjiVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            i1g.i(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            rji rjiVar = (rji) this.a;
            Parcel Q = rjiVar.Q(rjiVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            i1g.i(e);
            return 0;
        }
    }
}
