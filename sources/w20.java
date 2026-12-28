// default package

import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w20 implements m7, af9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j40 b;

    public /* synthetic */ w20(j40 j40Var, byte b) {
        this.a = b;
        this.b = j40Var;
    }

    @Override // af9
    public final boolean f(int i, View view) {
        if (!(view instanceof k40)) {
            return false;
        }
        j40 j40Var = this.b;
        if (j40Var.E0()) {
            return false;
        }
        k40 k40Var = (k40) view;
        j40Var.N0(k40Var, k40Var.getMessageObject());
        return true;
    }

    @Override // m7
    public final void h(int i) {
        byte b = this.a;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = j40.S2;
                    if (i < 6) {
                        MediaController.x().k0(true, fArr[i]);
                        j40Var.R0(true);
                        break;
                    }
                }
                break;
            case 1:
                if (i == 1 || i == 2) {
                    boolean z = fna.K0;
                    if ((z && i == 1) || (fna.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    j40Var.s1.f();
                    if (z != fna.K0) {
                        j40Var.q1.I0();
                        j40Var.I0(false);
                    }
                } else if (i == 4) {
                    if (fna.O0 == 1) {
                        fna.F(0);
                    } else {
                        fna.F(1);
                    }
                } else if (fna.O0 == 2) {
                    fna.F(0);
                } else {
                    fna.F(2);
                }
                j40Var.T0();
                break;
            default:
                j40Var.F0(i);
                break;
        }
    }
}
