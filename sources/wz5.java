// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wz5 extends kc9 {
    public final Context c;
    public final /* synthetic */ xz5 d;

    public wz5(xz5 xz5Var, Context context) {
        this.d = xz5Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // rc9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // rc9
    public final int d(int i) {
        return 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        TLObject M0;
        String str;
        xz5 xz5Var = this.d;
        long B1 = s87.B1((TLRPC.Peer) xz5Var.o1.get(i));
        int i2 = xz5Var.a;
        if (B1 > 0) {
            M0 = yg7.s1(i2).X1(Long.valueOf(B1));
            str = of6.M0(2131742987, null);
        } else {
            M0 = yg7.s1(i2).M0(Long.valueOf(-B1));
            str = null;
        }
        int i3 = xz5Var.r1;
        View view = od9Var.a;
        if (i3 == 0) {
            ((bka) view).c(B1, B1 == s87.B1(xz5Var.s1), null);
        } else {
            ((ug5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View ug5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            ug5Var = new bka(2, null, this.c);
            ug5Var.setLayoutParams(new ad9(ol.M(80.0f), ol.M(100.0f)));
        } else {
            ug5Var = new ug5(2, 0, null, this.c, false, i2 == 2);
        }
        return new vb9(ug5Var);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        od9Var.b();
        long B1 = s87.B1(this.d.s1);
        View view = od9Var.a;
        if (!(view instanceof ug5)) {
            bka bkaVar = (bka) view;
            bkaVar.b(B1 == bkaVar.getCurrentDialog(), false);
        } else {
            ug5 ug5Var = (ug5) view;
            Object object = ug5Var.getObject();
            ug5Var.c(B1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
