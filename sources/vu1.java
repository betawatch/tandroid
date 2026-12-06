// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vu1 extends utb {
    public gw1 w0;

    @Override // fub
    public final void H(int i, int i2, k97 k97Var) {
        a aVar;
        a aVar2;
        f97 T6;
        gw1 gw1Var = this.w0;
        if (gw1Var != null) {
            int min = Math.min(i2, gw1Var.getMessagesController().n4.Y1.f() + i);
            if (k97Var.d1() != 0 && (T6 = this.w0.T6(k97Var.d1())) != null && !T6.i) {
                k97Var = T6.h;
            }
            if (k97Var != null) {
                vv1 b = vv1.b(i, min, k97Var);
                if (b.i != null) {
                    ts1 ts1Var = this.w0.a0;
                    if (ts1Var != null && ts1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.fc(k97Var, b);
                        ts1 ts1Var2 = this.w0.a0;
                        if (ts1Var2 != null) {
                            ts1Var2.n1();
                            return;
                        }
                        return;
                    }
                    gw1 gw1Var2 = this.w0;
                    gw1Var2.D5 = b;
                    gw1Var2.F5 = k97Var;
                    gw1Var2.x5 = new o97(gw1Var2.h != null, gw1Var2.Z7(), se2.p0(this.w0.e));
                    gw1 gw1Var3 = this.w0;
                    gw1Var3.x5.f(gw1Var3.F5, gw1Var3.T6(k97Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = xg4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    xl3 xl3Var = new xl3(j);
                    gw1 gw1Var4 = this.w0;
                    xl3Var.E2 = gw1Var4;
                    gw1Var4.presentFragment(xl3Var);
                }
            }
        }
    }

    @Override // fub
    public final boolean a() {
        gw1 gw1Var;
        gw1 gw1Var2 = this.w0;
        if ((gw1Var2 != null && gw1Var2.a() == 489000) || (gw1Var = this.w0) == null) {
            return true;
        }
        if (!ai3.B(gw1Var.a()) && this.w0.Z7()) {
            return false;
        }
        aub aubVar = this.W;
        return aubVar == null || ((qd2) aubVar).getMessageObject() == null || ((qd2) this.W).getMessageObject().k == null || !((qd2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(gw1 gw1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = gw1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r3.w9.q0 == false) goto L42;
     */
    @Override // fub
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        aub aubVar;
        gw1 gw1Var;
        TLRPC.Chat chat;
        gw1 gw1Var2 = this.w0;
        if (gw1Var2 == null || gw1Var2.a() != 489000) {
            gw1 gw1Var3 = this.w0;
            boolean z = (gw1Var3 != null && gw1Var3.Z7()) || !((aubVar = this.W) == null || ((qd2) aubVar).getMessageObject() == null || ((qd2) this.W).getMessageObject().k == null || !((qd2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (gw1Var = this.w0) != null && gw1Var.h == null) {
                aub aubVar2 = this.W;
                if (aubVar2 != null) {
                    if (((qd2) aubVar2).getMessageObject() != null && ((qd2) this.W).getMessageObject().D != 23 && !((qd2) this.W).getMessageObject().T4() && !((qd2) this.W).getMessageObject().A3() && (((qd2) this.W).getMessageObject().y2 == null || ks9.c(((qd2) this.W).getMessageObject()))) {
                        gw1Var = this.w0;
                    }
                }
                if (!gw1Var.getMessagesController().l4.B(this.w0.l6) && !ijc.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || se2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fub
    public final int n() {
        gw1 gw1Var = this.w0;
        if (gw1Var == null) {
            return 0;
        }
        return gw1Var.ab;
    }

    @Override // fub
    public final int o() {
        gw1 gw1Var = this.w0;
        if (gw1Var == null) {
            return 0;
        }
        return (int) gw1Var.R9;
    }

    @Override // fub
    public final nvb p() {
        gw1 gw1Var = this.w0;
        if (gw1Var != null) {
            return gw1Var.Da;
        }
        return null;
    }

    @Override // fub
    public final int s(int i) {
        return svb.w0(i, this.w0.Da);
    }
}
