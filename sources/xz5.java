// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xz5 extends lc9 {
    public final Context c;
    public final /* synthetic */ yz5 d;

    public xz5(yz5 yz5Var, Context context) {
        this.d = yz5Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        return this.d.o1.size();
    }

    @Override // sc9
    public final int d(int i) {
        return 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        TLObject M0;
        String str;
        yz5 yz5Var = this.d;
        long B1 = t87.B1((TLRPC.Peer) yz5Var.o1.get(i));
        int i2 = yz5Var.a;
        if (B1 > 0) {
            M0 = zg7.s1(i2).X1(Long.valueOf(B1));
            str = pf6.M0(2131742987, null);
        } else {
            M0 = zg7.s1(i2).M0(Long.valueOf(-B1));
            str = null;
        }
        int i3 = yz5Var.r1;
        View view = pd9Var.a;
        if (i3 == 0) {
            ((cka) view).c(B1, B1 == t87.B1(yz5Var.s1), null);
        } else {
            ((vg5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View vg5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            vg5Var = new cka(2, null, this.c);
            vg5Var.setLayoutParams(new bd9(ol.M(80.0f), ol.M(100.0f)));
        } else {
            vg5Var = new vg5(2, 0, null, this.c, false, i2 == 2);
        }
        return new wb9(vg5Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        pd9Var.b();
        long B1 = t87.B1(this.d.s1);
        View view = pd9Var.a;
        if (!(view instanceof vg5)) {
            cka ckaVar = (cka) view;
            ckaVar.b(B1 == ckaVar.getCurrentDialog(), false);
        } else {
            vg5 vg5Var = (vg5) view;
            Object object = vg5Var.getObject();
            vg5Var.c(B1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
