// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yz5 extends lc9 {
    public final Context c;
    public final /* synthetic */ zz5 d;

    public yz5(zz5 zz5Var, Context context) {
        this.d = zz5Var;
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
        zz5 zz5Var = this.d;
        long C1 = u87.C1((TLRPC.Peer) zz5Var.o1.get(i));
        int i2 = zz5Var.a;
        if (C1 > 0) {
            M0 = ah7.s1(i2).X1(Long.valueOf(C1));
            str = qf6.M0(2131742985, null);
        } else {
            M0 = ah7.s1(i2).M0(Long.valueOf(-C1));
            str = null;
        }
        int i3 = zz5Var.r1;
        View view = pd9Var.a;
        if (i3 == 0) {
            ((cka) view).c(C1, C1 == u87.C1(zz5Var.s1), null);
        } else {
            ((wg5) view).e(M0, null, str, i != b() - 1);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View wg5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            wg5Var = new cka(2, null, this.c);
            wg5Var.setLayoutParams(new bd9(pl.M(80.0f), pl.M(100.0f)));
        } else {
            wg5Var = new wg5(2, 0, null, this.c, false, i2 == 2);
        }
        return new wb9(wg5Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        pd9Var.b();
        long C1 = u87.C1(this.d.s1);
        View view = pd9Var.a;
        if (!(view instanceof wg5)) {
            cka ckaVar = (cka) view;
            ckaVar.b(C1 == ckaVar.getCurrentDialog(), false);
        } else {
            wg5 wg5Var = (wg5) view;
            Object object = wg5Var.getObject();
            wg5Var.c(C1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
