// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zi2 {
    public final q6f a;

    public zi2(q6f q6fVar) {
        w1f.h(q6fVar);
        this.a = q6fVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zi2)) {
            return false;
        }
        try {
            q6f q6fVar = this.a;
            q6f q6fVar2 = ((zi2) obj).a;
            xwe xweVar = (xwe) q6fVar;
            Parcel R = xweVar.R();
            brd.c(R, q6fVar2);
            Parcel Q = xweVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            s5d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            xwe xweVar = (xwe) this.a;
            Parcel Q = xweVar.Q(xweVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            s5d.k(e);
            return 0;
        }
    }
}
