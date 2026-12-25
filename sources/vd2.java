// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vd2 extends tn9 {
    public final /* synthetic */ wd2 c;

    public vd2(wd2 wd2Var) {
        this.c = wd2Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 1;
    }

    @Override // zn9
    public final int b() {
        return this.c.l3.R.size() + 2;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.l3.R.size() ? 1 : 2;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        wd2 wd2Var = this.c;
        xd2 xd2Var = wd2Var.l3;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            tr5 tr5Var = (tr5) view;
            f8c.h(d7c.X5, wd2Var.r2, tr5Var);
            tr5Var.setText(uo6.M0(xd2Var.u0 ? 2131752371 : 2131743093, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((m4c) view).setText(uo6.M0(xd2Var.u0 ? 2131752370 : 2131743092, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) xd2Var.R.get(i - 1);
        uh1 uh1Var = (uh1) view;
        if (uh1Var.M) {
            xd2Var.S = null;
        }
        uh1Var.I = !xd2Var.u0;
        uh1Var.a(tL_username, i < xd2Var.R.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        xd2Var.S = uh1Var;
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        wd2 wd2Var = this.c;
        z6c z6cVar = wd2Var.r2;
        if (i == 0) {
            return new en9(new tr5(wd2Var.getContext(), z6cVar));
        }
        if (i == 1) {
            return new en9(new qh1(this, wd2Var.getContext(), z6cVar));
        }
        if (i != 2) {
            return null;
        }
        return new en9(new m4c(12, z6cVar, wd2Var.getContext()));
    }
}
