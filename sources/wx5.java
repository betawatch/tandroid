// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wx5 extends t99 {
    public final Context c;
    public final /* synthetic */ xx5 d;

    public wx5(xx5 xx5Var, Context context) {
        this.d = xx5Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        return this.d.s1.size();
    }

    @Override // aa9
    public final int d(int i) {
        return 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        TLObject N0;
        String str;
        xx5 xx5Var = this.d;
        long B1 = s67.B1((TLRPC.Peer) xx5Var.s1.get(i));
        int i2 = xx5Var.a;
        if (B1 > 0) {
            N0 = ye7.t1(i2).Y1(Long.valueOf(B1));
            str = nd6.M0(2131742969, null);
        } else {
            N0 = ye7.t1(i2).N0(Long.valueOf(-B1));
            str = null;
        }
        int i3 = xx5Var.v1;
        View view = xa9Var.a;
        if (i3 == 0) {
            ((hha) view).c(B1, B1 == s67.B1(xx5Var.w1), null);
        } else {
            ((ue5) view).e(N0, null, str, i != b() - 1);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View ue5Var;
        int i2 = this.d.v1;
        if (i2 == 0) {
            ue5Var = new hha(2, null, this.c);
            ue5Var.setLayoutParams(new ja9(hm.L(80.0f), hm.L(100.0f)));
        } else {
            ue5Var = new ue5(2, 0, null, this.c, false, i2 == 2);
        }
        return new e99(ue5Var);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        xa9Var.b();
        long B1 = s67.B1(this.d.w1);
        View view = xa9Var.a;
        if (!(view instanceof ue5)) {
            hha hhaVar = (hha) view;
            hhaVar.b(B1 == hhaVar.getCurrentDialog(), false);
        } else {
            ue5 ue5Var = (ue5) view;
            Object object = ue5Var.getObject();
            ue5Var.c(B1 == (object != null ? object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : ((TLRPC.User) object).id : 0L), false);
        }
    }
}
