// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class y10 implements o7, sd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l30 b;

    public /* synthetic */ y10(l30 l30Var, byte b) {
        this.a = b;
        this.b = l30Var;
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        if (!(view instanceof m30)) {
            return false;
        }
        l30 l30Var = this.b;
        if (l30Var.D0()) {
            return false;
        }
        m30 m30Var = (m30) view;
        l30Var.M0(m30Var, m30Var.getMessageObject());
        return true;
    }

    @Override // o7
    public final void g(int i) {
        byte b = this.a;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = l30.P2;
                    if (i < 6) {
                        MediaController.z().o0(true, fArr[i]);
                        l30Var.Q0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = fma.J0;
                    if ((z && i == 1) || (fma.I0 && i == 2)) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(i);
                    }
                    l30Var.p1.f();
                    if (z != fma.J0) {
                        l30Var.n1.G0();
                        l30Var.H0(false);
                    }
                } else if (i == 4) {
                    if (fma.N0 == 1) {
                        fma.D(0);
                    } else {
                        fma.D(1);
                    }
                } else if (fma.N0 == 2) {
                    fma.D(0);
                } else {
                    fma.D(2);
                }
                l30Var.S0();
                break;
            default:
                l30Var.E0(i);
                break;
        }
    }
}
