// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wd2 extends to9 {
    public final /* synthetic */ xd2 c;

    public wd2(xd2 xd2Var) {
        this.c = xd2Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 1;
    }

    @Override // zo9
    public final int b() {
        return this.c.l3.R.size() + 2;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.l3.R.size() ? 1 : 2;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        xd2 xd2Var = this.c;
        yd2 yd2Var = xd2Var.l3;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            xr5 xr5Var = (xr5) view;
            n9c.h(l8c.X5, xd2Var.r2, xr5Var);
            xr5Var.setText(xo6.M0(yd2Var.u0 ? 2131752371 : 2131743090, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((s5c) view).setText(xo6.M0(yd2Var.u0 ? 2131752370 : 2131743089, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) yd2Var.R.get(i - 1);
        wh1 wh1Var = (wh1) view;
        if (wh1Var.M) {
            yd2Var.S = null;
        }
        wh1Var.I = !yd2Var.u0;
        wh1Var.a(tL_username, i < yd2Var.R.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        yd2Var.S = wh1Var;
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        xd2 xd2Var = this.c;
        h8c h8cVar = xd2Var.r2;
        if (i == 0) {
            return new eo9(new xr5(xd2Var.getContext(), h8cVar));
        }
        if (i == 1) {
            return new eo9(new sh1(this, xd2Var.getContext(), h8cVar));
        }
        if (i != 2) {
            return null;
        }
        return new eo9(new s5c(12, h8cVar, xd2Var.getContext()));
    }
}
