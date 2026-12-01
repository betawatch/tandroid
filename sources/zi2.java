// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zi2 {
    public final r6f a;

    public zi2(r6f r6fVar) {
        x1f.h(r6fVar);
        this.a = r6fVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zi2)) {
            return false;
        }
        try {
            r6f r6fVar = this.a;
            r6f r6fVar2 = ((zi2) obj).a;
            ywe yweVar = (ywe) r6fVar;
            Parcel R = yweVar.R();
            crd.c(R, r6fVar2);
            Parcel Q = yweVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            u5d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            ywe yweVar = (ywe) this.a;
            Parcel Q = yweVar.Q(yweVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            u5d.k(e);
            return 0;
        }
    }
}
