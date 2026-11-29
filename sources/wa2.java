// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wa2 extends t99 {
    public final /* synthetic */ xa2 c;

    public wa2(xa2 xa2Var) {
        this.c = xa2Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 1;
    }

    @Override // aa9
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.i3.O.size() ? 1 : 2;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        xa2 xa2Var = this.c;
        ya2 ya2Var = xa2Var.i3;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            fh5 fh5Var = (fh5) view;
            asb.h(brb.d6, xa2Var.o2, fh5Var);
            fh5Var.setText(nd6.M0(2131743267, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((job) view).setText(nd6.M0(2131743266, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) ya2Var.O.get(i - 1);
        rf1 rf1Var = (rf1) view;
        if (rf1Var.I) {
            ya2Var.P = null;
        }
        rf1Var.a(tL_username, i < ya2Var.O.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        ya2Var.P = rf1Var;
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        xa2 xa2Var = this.c;
        wqb wqbVar = xa2Var.o2;
        if (i == 0) {
            return new e99(new fh5(xa2Var.getContext(), wqbVar));
        }
        if (i == 1) {
            return new e99(new nf1(this, xa2Var.getContext(), wqbVar));
        }
        if (i != 2) {
            return null;
        }
        return new e99(new job(12, wqbVar, xa2Var.getContext()));
    }
}
