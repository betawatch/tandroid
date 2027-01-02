// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yig {
    public final /* synthetic */ ie1 a;

    public yig(ie1 ie1Var) {
        this.a = ie1Var;
    }

    public final void a() {
        ie1 ie1Var = this.a;
        rlg rlgVar = ie1Var.e;
        if (rlgVar != null) {
            try {
                pa9 pa9Var = ie1Var.j;
                if (pa9Var != null) {
                    pa9Var.u();
                }
                glg glgVar = (glg) rlgVar;
                Parcel R = glgVar.R();
                int i = rtg.a;
                R.writeInt(0);
                glgVar.V(R, 1);
            } catch (RemoteException e) {
                ie1.m.a(e, "Unable to call %s on %s.", "onConnected", rlg.class.getSimpleName());
            }
            abb abbVar = ie1Var.l;
            if (abbVar != null) {
                ll2.P((ll2) abbVar.b, new vui(new eh8(3)));
            }
        }
    }
}
