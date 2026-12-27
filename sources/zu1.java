// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zu1 extends ji7 {
    public final /* synthetic */ qx1 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu1(qx1 qx1Var, Context context, qx1 qx1Var2, go0 go0Var, lh7 lh7Var, TLRPC.User user, TLRPC.Chat chat, int i, fi7 fi7Var, int i2, boolean z) {
        super(context, qx1Var2, go0Var, lh7Var, user, chat, i, fi7Var, i2, z);
        this.L = qx1Var;
    }

    @Override // ji7
    public final void b() {
        hh7 hh7Var;
        fx1 fx1Var;
        qx1 qx1Var = this.L;
        fx1 fx1Var2 = qx1Var.I5;
        if (fx1Var2 == null || (hh7Var = fx1Var2.a) == null || !((fx1Var = qx1Var.C5.d) == null || fx1Var.a == null || hh7Var.i1() == qx1Var.C5.d.a.i1())) {
            qx1Var.I5 = qx1Var.C5.d;
        }
    }

    @Override // ji7
    public final void c(boolean z) {
        int i;
        boolean z2;
        jh7 jh7Var;
        a(false);
        qx1 qx1Var = this.L;
        lh7 lh7Var = qx1Var.C5;
        if (lh7Var != null) {
            if (!z) {
                qx1Var.J5 = true;
            }
            jh7 jh7Var2 = lh7Var.b;
            if (jh7Var2 != null) {
                int size = jh7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    hh7 hh7Var = (hh7) qx1Var.C5.b.e.get(i2);
                    if (hh7Var.O4()) {
                        i = 3;
                    } else if (hh7Var.e4()) {
                        if (i != 2) {
                            i = hh7Var.k4() ? 2 : 1;
                        }
                    } else if (hh7Var.L3()) {
                        z2 = true;
                    }
                    qx1Var.t6[0].put(hh7Var.i1(), hh7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle k = jl4.k(3, "onlySelect", "dialogsType", true);
            k.putBoolean("quote", !z);
            boolean z3 = (z || (jh7Var = qx1Var.C5.a) == null || jh7Var.e.isEmpty() || qx1Var.C5.d != null) ? false : true;
            k.putBoolean("reply_to", z3);
            if (z3) {
                qx1Var.hb(k, (hh7) qx1Var.C5.a.e.get(0));
            }
            k.putInt("hasPoll", i);
            k.putBoolean("hasInvoice", z2);
            jh7 jh7Var3 = qx1Var.C5.b;
            k.putInt("messagesCount", jh7Var3 != null ? jh7Var3.e.size() : 0);
            k.putBoolean("canSelectTopics", true);
            yp3 yp3Var = new yp3(k);
            yp3Var.H2 = qx1Var;
            qx1Var.presentFragment(yp3Var);
        }
    }
}
