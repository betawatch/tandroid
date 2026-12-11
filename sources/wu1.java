// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wu1 extends mub {
    public hw1 w0;

    @Override // xub
    public final void H(int i, int i2, ca7 ca7Var) {
        a aVar;
        a aVar2;
        x97 U6;
        hw1 hw1Var = this.w0;
        if (hw1Var != null) {
            int min = Math.min(i2, hw1Var.getMessagesController().n4.X1.f() + i);
            if (ca7Var.d1() != 0 && (U6 = this.w0.U6(ca7Var.d1())) != null && !U6.i) {
                ca7Var = U6.h;
            }
            if (ca7Var != null) {
                wv1 b = wv1.b(i, min, ca7Var);
                if (b.i != null) {
                    ws1 ws1Var = this.w0.a0;
                    if (ws1Var != null && ws1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.M5(false);
                            }
                        }
                        this.w0.gc(ca7Var, b);
                        ws1 ws1Var2 = this.w0.a0;
                        if (ws1Var2 != null) {
                            ws1Var2.n1();
                            return;
                        }
                        return;
                    }
                    hw1 hw1Var2 = this.w0;
                    hw1Var2.D5 = b;
                    hw1Var2.F5 = ca7Var;
                    hw1Var2.x5 = new ga7(hw1Var2.h != null, hw1Var2.a8(), ve2.p0(this.w0.e));
                    hw1 hw1Var3 = this.w0;
                    hw1Var3.x5.f(hw1Var3.F5, hw1Var3.U6(ca7Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = ah4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    am3 am3Var = new am3(j);
                    hw1 hw1Var4 = this.w0;
                    am3Var.E2 = hw1Var4;
                    hw1Var4.presentFragment(am3Var);
                }
            }
        }
    }

    @Override // xub
    public final boolean a() {
        hw1 hw1Var;
        hw1 hw1Var2 = this.w0;
        if ((hw1Var2 != null && hw1Var2.a() == 489000) || (hw1Var = this.w0) == null) {
            return true;
        }
        if (!fi3.B(hw1Var.a()) && this.w0.a8()) {
            return false;
        }
        sub subVar = this.W;
        return subVar == null || ((td2) subVar).getMessageObject() == null || ((td2) this.W).getMessageObject().k == null || !((td2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(hw1 hw1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = hw1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r3.w9.q0 == false) goto L42;
     */
    @Override // xub
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        sub subVar;
        hw1 hw1Var;
        TLRPC.Chat chat;
        hw1 hw1Var2 = this.w0;
        if (hw1Var2 == null || hw1Var2.a() != 489000) {
            hw1 hw1Var3 = this.w0;
            boolean z = (hw1Var3 != null && hw1Var3.a8()) || !((subVar = this.W) == null || ((td2) subVar).getMessageObject() == null || ((td2) this.W).getMessageObject().k == null || !((td2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (hw1Var = this.w0) != null && hw1Var.h == null) {
                sub subVar2 = this.W;
                if (subVar2 != null) {
                    if (((td2) subVar2).getMessageObject() != null && ((td2) this.W).getMessageObject().D != 23 && !((td2) this.W).getMessageObject().T4() && !((td2) this.W).getMessageObject().A3() && (((td2) this.W).getMessageObject().y2 == null || ys9.c(((td2) this.W).getMessageObject()))) {
                        hw1Var = this.w0;
                    }
                }
                if (!hw1Var.getMessagesController().l4.B(this.w0.l6) && !rjc.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || ve2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // xub
    public final int n() {
        hw1 hw1Var = this.w0;
        if (hw1Var == null) {
            return 0;
        }
        return hw1Var.eb;
    }

    @Override // xub
    public final int o() {
        hw1 hw1Var = this.w0;
        if (hw1Var == null) {
            return 0;
        }
        return (int) hw1Var.R9;
    }

    @Override // xub
    public final ewb p() {
        hw1 hw1Var = this.w0;
        if (hw1Var != null) {
            return hw1Var.Ha;
        }
        return null;
    }

    @Override // xub
    public final int s(int i) {
        return jwb.w0(i, this.w0.Ha);
    }
}
