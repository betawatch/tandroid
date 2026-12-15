// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vu1 extends kwb {
    public gw1 w0;

    @Override // vwb
    public final void H(int i, int i2, db7 db7Var) {
        a aVar;
        a aVar2;
        ya7 S6;
        gw1 gw1Var = this.w0;
        if (gw1Var != null) {
            int min = Math.min(i2, gw1Var.getMessagesController().n4.W1.f() + i);
            if (db7Var.d1() != 0 && (S6 = this.w0.S6(db7Var.d1())) != null && !S6.i) {
                db7Var = S6.h;
            }
            if (db7Var != null) {
                vv1 b = vv1.b(i, min, db7Var);
                if (b.i != null) {
                    ws1 ws1Var = this.w0.a0;
                    if (ws1Var != null && ws1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.K5(false);
                            }
                        }
                        this.w0.dc(db7Var, b);
                        ws1 ws1Var2 = this.w0.a0;
                        if (ws1Var2 != null) {
                            ws1Var2.n1();
                            return;
                        }
                        return;
                    }
                    gw1 gw1Var2 = this.w0;
                    gw1Var2.D5 = b;
                    gw1Var2.F5 = db7Var;
                    gw1Var2.x5 = new hb7(gw1Var2.h != null, gw1Var2.W7(), bf2.p0(this.w0.e));
                    gw1 gw1Var3 = this.w0;
                    gw1Var3.x5.f(gw1Var3.F5, gw1Var3.S6(db7Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = jo4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    om3 om3Var = new om3(j);
                    gw1 gw1Var4 = this.w0;
                    om3Var.E2 = gw1Var4;
                    gw1Var4.presentFragment(om3Var);
                }
            }
        }
    }

    @Override // vwb
    public final boolean a() {
        gw1 gw1Var;
        gw1 gw1Var2 = this.w0;
        if ((gw1Var2 != null && gw1Var2.a() == 489000) || (gw1Var = this.w0) == null) {
            return true;
        }
        if (!si3.B(gw1Var.a()) && this.w0.W7()) {
            return false;
        }
        qwb qwbVar = this.W;
        return qwbVar == null || ((yd2) qwbVar).getMessageObject() == null || ((yd2) this.W).getMessageObject().k == null || !((yd2) this.W).getMessageObject().k.noforwards;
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
    @Override // vwb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        qwb qwbVar;
        gw1 gw1Var;
        TLRPC.Chat chat;
        gw1 gw1Var2 = this.w0;
        if (gw1Var2 == null || gw1Var2.a() != 489000) {
            gw1 gw1Var3 = this.w0;
            boolean z = (gw1Var3 != null && gw1Var3.W7()) || !((qwbVar = this.W) == null || ((yd2) qwbVar).getMessageObject() == null || ((yd2) this.W).getMessageObject().k == null || !((yd2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (gw1Var = this.w0) != null && gw1Var.h == null) {
                qwb qwbVar2 = this.W;
                if (qwbVar2 != null) {
                    if (((yd2) qwbVar2).getMessageObject() != null && ((yd2) this.W).getMessageObject().D != 23 && !((yd2) this.W).getMessageObject().V4() && !((yd2) this.W).getMessageObject().B3() && (((yd2) this.W).getMessageObject().y2 == null || ku9.c(((yd2) this.W).getMessageObject()))) {
                        gw1Var = this.w0;
                    }
                }
                if (!gw1Var.getMessagesController().l4.B(this.w0.l6) && !wlc.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || bf2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vwb
    public final int n() {
        gw1 gw1Var = this.w0;
        if (gw1Var == null) {
            return 0;
        }
        return gw1Var.db;
    }

    @Override // vwb
    public final int o() {
        gw1 gw1Var = this.w0;
        if (gw1Var == null) {
            return 0;
        }
        return (int) gw1Var.R9;
    }

    @Override // vwb
    public final cyb p() {
        gw1 gw1Var = this.w0;
        if (gw1Var != null) {
            return gw1Var.Ga;
        }
        return null;
    }

    @Override // vwb
    public final int s(int i) {
        return gyb.u0(i, this.w0.Ga);
    }
}
