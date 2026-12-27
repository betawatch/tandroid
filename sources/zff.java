// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zff {
    public final /* synthetic */ kg1 a;

    public zff(kg1 kg1Var) {
        this.a = kg1Var;
    }

    public final void a() {
        kg1 kg1Var = this.a;
        sif sifVar = kg1Var.e;
        if (sifVar != null) {
            try {
                gq9 gq9Var = kg1Var.j;
                if (gq9Var != null) {
                    gq9Var.u();
                }
                hif hifVar = (hif) sifVar;
                Parcel R = hifVar.R();
                int i = sqf.a;
                R.writeInt(0);
                hifVar.V(R, 1);
            } catch (RemoteException e) {
                kg1.m.a(e, "Unable to call %s on %s.", "onConnected", sif.class.getSimpleName());
            }
            hde hdeVar = kg1Var.l;
            if (hdeVar != null) {
                iq2.K((iq2) hdeVar.b, new bsh(new ku8(3)));
            }
        }
    }
}
