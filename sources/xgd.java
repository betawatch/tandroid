// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xgd implements jhd {
    public final lhd a;

    public xgd(lhd lhdVar) {
        this.a = lhdVar;
    }

    @Override // jhd
    public final void J0(int i) {
        lhd lhdVar = this.a;
        lhdVar.h();
        lhdVar.p.c(i);
    }

    @Override // jhd
    public final boolean c1() {
        lhd lhdVar = this.a;
        lhdVar.o.getClass();
        lhdVar.h();
        return true;
    }

    @Override // jhd
    public final th0 g(th0 th0Var) {
        lhd lhdVar = this.a;
        try {
            ghd ghdVar = lhdVar.o;
            x37 x37Var = ghdVar.N;
            ((Set) x37Var.b).add(th0Var);
            th0Var.g.set((eid) x37Var.c);
            yo yoVar = th0Var.o;
            b65 b65Var = (b65) ghdVar.F.get(yoVar);
            n7f.i(b65Var, "Appropriate Api was not requested.");
            if (!b65Var.q() && lhdVar.i.containsKey(yoVar)) {
                th0Var.o(new Status(17, null, null, null));
                return th0Var;
            }
            try {
                th0Var.n(b65Var);
            } catch (DeadObjectException e) {
                th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return th0Var;
        } catch (DeadObjectException unused) {
            wgd wgdVar = new wgd(this, this);
            ehd ehdVar = lhdVar.e;
            ehdVar.sendMessage(ehdVar.obtainMessage(1, wgdVar));
            return th0Var;
        }
    }

    @Override // jhd
    public final void a() {
    }

    @Override // jhd
    public final void x1() {
    }

    @Override // jhd
    public final void O(Bundle bundle) {
    }

    @Override // jhd
    public final void h1(mv2 mv2Var, ap apVar, boolean z) {
    }
}
