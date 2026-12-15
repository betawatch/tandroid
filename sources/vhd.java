// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vhd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7c b;

    public vhd(z7c z7cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(z7cVar);
                this.b = z7cVar;
                break;
            default:
                Objects.requireNonNull(z7cVar);
                this.b = z7cVar;
                break;
        }
    }

    public final int a() {
        switch (this.a) {
            case 0:
                return 1;
            default:
                return 5;
        }
    }

    public final void b() {
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                cn9 cn9Var = (cn9) z7cVar.b;
                n7a n7aVar = (n7a) cn9Var.b;
                ccf ccfVar = (ccf) cn9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = ccfVar.R();
                    lwd.b(R, bundle);
                    ccfVar.V(R, 2);
                    hxd.b(bundle, null);
                    Parcel Q = ccfVar.Q(ccfVar.R(), 8);
                    kr5 T = iz7.T(Q.readStrongBinder());
                    Q.recycle();
                    cn9Var.d = (View) iz7.U(T);
                    n7aVar.removeAllViews();
                    n7aVar.addView((View) cn9Var.d);
                    break;
                } catch (RemoteException e) {
                    zad.g(e);
                    return;
                }
            default:
                cn9 cn9Var2 = (cn9) z7cVar.b;
                cn9Var2.getClass();
                try {
                    ccf ccfVar2 = (ccf) cn9Var2.c;
                    ccfVar2.V(ccfVar2.R(), 3);
                    break;
                } catch (RemoteException e2) {
                    zad.g(e2);
                }
        }
    }
}
