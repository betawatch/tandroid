// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vc2 extends an9 {
    public final /* synthetic */ wc2 c;

    public vc2(wc2 wc2Var) {
        this.c = wc2Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 1;
    }

    @Override // gn9
    public final int b() {
        return this.c.m3.R.size() + 2;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.m3.R.size() ? 1 : 2;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        wc2 wc2Var = this.c;
        xc2 xc2Var = wc2Var.m3;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            qq5 qq5Var = (qq5) view;
            m7c.h(j6c.X5, wc2Var.r2, qq5Var);
            qq5Var.setText(on6.M0(2131743166, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((r3c) view).setText(on6.M0(2131743165, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) xc2Var.R.get(i - 1);
        yg1 yg1Var = (yg1) view;
        if (yg1Var.L) {
            xc2Var.S = null;
        }
        yg1Var.a(tL_username, i < xc2Var.R.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        xc2Var.S = yg1Var;
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        wc2 wc2Var = this.c;
        f6c f6cVar = wc2Var.r2;
        if (i == 0) {
            return new lm9(new qq5(wc2Var.getContext(), f6cVar));
        }
        if (i == 1) {
            return new lm9(new ug1(this, wc2Var.getContext(), f6cVar));
        }
        if (i != 2) {
            return null;
        }
        return new lm9(new r3c(12, f6cVar, wc2Var.getContext()));
    }
}
