// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vgd implements hhd {
    public final jhd a;

    public vgd(jhd jhdVar) {
        this.a = jhdVar;
    }

    @Override // hhd
    public final void J0(int i) {
        jhd jhdVar = this.a;
        jhdVar.h();
        jhdVar.p.c(i);
    }

    @Override // hhd
    public final boolean c1() {
        jhd jhdVar = this.a;
        jhdVar.o.getClass();
        jhdVar.h();
        return true;
    }

    @Override // hhd
    public final th0 g(th0 th0Var) {
        jhd jhdVar = this.a;
        try {
            ehd ehdVar = jhdVar.o;
            v37 v37Var = ehdVar.N;
            ((Set) v37Var.b).add(th0Var);
            th0Var.g.set((cid) v37Var.c);
            yo yoVar = th0Var.o;
            z55 z55Var = (z55) ehdVar.F.get(yoVar);
            l7f.i(z55Var, "Appropriate Api was not requested.");
            if (!z55Var.q() && jhdVar.i.containsKey(yoVar)) {
                th0Var.o(new Status(17, null, null, null));
                return th0Var;
            }
            try {
                th0Var.n(z55Var);
            } catch (DeadObjectException e) {
                th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return th0Var;
        } catch (DeadObjectException unused) {
            ugd ugdVar = new ugd(this, this);
            chd chdVar = jhdVar.e;
            chdVar.sendMessage(chdVar.obtainMessage(1, ugdVar));
            return th0Var;
        }
    }

    @Override // hhd
    public final void a() {
    }

    @Override // hhd
    public final void x1() {
    }

    @Override // hhd
    public final void O(Bundle bundle) {
    }

    @Override // hhd
    public final void h1(mv2 mv2Var, ap apVar, boolean z) {
    }
}
