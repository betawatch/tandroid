// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vfd {
    public final /* synthetic */ ae1 a;

    public vfd(ae1 ae1Var) {
        this.a = ae1Var;
    }

    public final void a() {
        ae1 ae1Var = this.a;
        rid ridVar = ae1Var.e;
        if (ridVar != null) {
            try {
                pe9 pe9Var = ae1Var.j;
                if (pe9Var != null) {
                    pe9Var.u();
                }
                gid gidVar = (gid) ridVar;
                Parcel R = gidVar.R();
                int i = tqd.a;
                R.writeInt(0);
                gidVar.V(R, 1);
            } catch (RemoteException e) {
                ae1.m.a(e, "Unable to call %s on %s.", "onConnected", rid.class.getSimpleName());
            }
            osd osdVar = ae1Var.l;
            if (osdVar != null) {
                dn2.L((dn2) osdVar.b, new fsf(new fj8(3)));
            }
        }
    }
}
