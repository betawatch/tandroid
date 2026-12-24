// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv2 b;

    public xud(qv2 qv2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(qv2Var);
                this.b = qv2Var;
                break;
            default:
                Objects.requireNonNull(qv2Var);
                this.b = qv2Var;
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
        qv2 qv2Var = this.b;
        switch (b) {
            case 0:
                xh8 xh8Var = (xh8) qv2Var.a;
                wga wgaVar = (wga) xh8Var.b;
                xof xofVar = (xof) xh8Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = xofVar.R();
                    j9e.b(R, bundle);
                    xofVar.V(R, 2);
                    fae.b(bundle, null);
                    Parcel Q = xofVar.Q(xofVar.R(), 8);
                    lx5 T = a78.T(Q.readStrongBinder());
                    Q.recycle();
                    xh8Var.d = (View) a78.U(T);
                    wgaVar.removeAllViews();
                    wgaVar.addView((View) xh8Var.d);
                    break;
                } catch (RemoteException e) {
                    uod.k(e);
                    return;
                }
            default:
                xh8 xh8Var2 = (xh8) qv2Var.a;
                xh8Var2.getClass();
                try {
                    xof xofVar2 = (xof) xh8Var2.c;
                    xofVar2.V(xofVar2.R(), 3);
                    break;
                } catch (RemoteException e2) {
                    uod.k(e2);
                }
        }
    }
}
