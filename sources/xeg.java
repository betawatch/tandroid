// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xeg implements jfg {
    public final lfg a;

    public xeg(lfg lfgVar) {
        this.a = lfgVar;
    }

    @Override // jfg
    public final void a0(int i) {
        lfg lfgVar = this.a;
        lfgVar.h();
        lfgVar.p.Z(i);
    }

    @Override // jfg
    public final di0 e(di0 di0Var) {
        lfg lfgVar = this.a;
        try {
            gfg gfgVar = lfgVar.o;
            e17 e17Var = gfgVar.Q;
            ((Set) e17Var.b).add(di0Var);
            di0Var.g.set((fgg) e17Var.c);
            mp mpVar = di0Var.o;
            w45 w45Var = (w45) gfgVar.I.get(mpVar);
            z6i.i(w45Var, "Appropriate Api was not requested.");
            if (!w45Var.q() && lfgVar.i.containsKey(mpVar)) {
                di0Var.o(new Status(17, null, null, null));
                return di0Var;
            }
            try {
                di0Var.n(w45Var);
            } catch (DeadObjectException e) {
                di0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                di0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return di0Var;
        } catch (DeadObjectException unused) {
            weg wegVar = new weg(this, this);
            efg efgVar = lfgVar.e;
            efgVar.sendMessage(efgVar.obtainMessage(1, wegVar));
            return di0Var;
        }
    }

    @Override // jfg
    public final boolean o0() {
        lfg lfgVar = this.a;
        lfgVar.o.getClass();
        lfgVar.h();
        return true;
    }

    @Override // jfg
    public final void C0() {
    }

    @Override // jfg
    public final void d() {
    }

    @Override // jfg
    public final void k(Bundle bundle) {
    }

    @Override // jfg
    public final void A0(gt2 gt2Var, op opVar, boolean z) {
    }
}
