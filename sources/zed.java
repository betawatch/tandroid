// default package

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zed implements lfd {
    public final nfd a;

    public zed(nfd nfdVar) {
        this.a = nfdVar;
    }

    @Override // lfd
    public final void G0(int i) {
        nfd nfdVar = this.a;
        nfdVar.h();
        nfdVar.p.A0(i);
    }

    @Override // lfd
    public final sh0 c(sh0 sh0Var) {
        nfd nfdVar = this.a;
        try {
            ifd ifdVar = nfdVar.o;
            i37 i37Var = ifdVar.N;
            ((Set) i37Var.b).add(sh0Var);
            sh0Var.g.set((ggd) i37Var.c);
            xo xoVar = sh0Var.o;
            h55 h55Var = (h55) ifdVar.F.get(xoVar);
            o5f.i(h55Var, "Appropriate Api was not requested.");
            if (!h55Var.q() && nfdVar.i.containsKey(xoVar)) {
                sh0Var.o(new Status(17, null, null, null));
                return sh0Var;
            }
            try {
                sh0Var.n(h55Var);
            } catch (DeadObjectException e) {
                sh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                sh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return sh0Var;
        } catch (DeadObjectException unused) {
            yed yedVar = new yed(this, this);
            gfd gfdVar = nfdVar.e;
            gfdVar.sendMessage(gfdVar.obtainMessage(1, yedVar));
            return sh0Var;
        }
    }

    @Override // lfd
    public final boolean h1() {
        nfd nfdVar = this.a;
        nfdVar.o.getClass();
        nfdVar.h();
        return true;
    }

    @Override // lfd
    public final void I1() {
    }

    @Override // lfd
    public final void a() {
    }

    @Override // lfd
    public final void I(Bundle bundle) {
    }

    @Override // lfd
    public final void s1(bv2 bv2Var, zo zoVar, boolean z) {
    }
}
