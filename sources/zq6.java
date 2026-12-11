// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zq6 {
    public final yid a;

    public zq6(yid yidVar) {
        f5f.h(yidVar);
        this.a = yidVar;
    }

    public final void a(el0 el0Var) {
        yid yidVar = this.a;
        try {
            mq5 mq5Var = el0Var.a;
            fvf fvfVar = (fvf) yidVar;
            Parcel R = fvfVar.R();
            iud.c(R, mq5Var);
            fvfVar.V(R, 18);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zq6)) {
            return false;
        }
        try {
            yid yidVar = this.a;
            yid yidVar2 = ((zq6) obj).a;
            fvf fvfVar = (fvf) yidVar;
            Parcel R = fvfVar.R();
            iud.c(R, yidVar2);
            Parcel Q = fvfVar.Q(R, 16);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            t8d.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            fvf fvfVar = (fvf) this.a;
            Parcel Q = fvfVar.Q(fvfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            t8d.j(e);
            return 0;
        }
    }
}
