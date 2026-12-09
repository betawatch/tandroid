// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zu1 extends qub {
    public kw1 w0;

    @Override // bvb
    public final void H(int i, int i2, pa7 pa7Var) {
        a aVar;
        a aVar2;
        ka7 T6;
        kw1 kw1Var = this.w0;
        if (kw1Var != null) {
            int min = Math.min(i2, kw1Var.getMessagesController().n4.Y1.f() + i);
            if (pa7Var.d1() != 0 && (T6 = this.w0.T6(pa7Var.d1())) != null && !T6.i) {
                pa7Var = T6.h;
            }
            if (pa7Var != null) {
                zv1 b = zv1.b(i, min, pa7Var);
                if (b.i != null) {
                    ys1 ys1Var = this.w0.a0;
                    if (ys1Var != null && ys1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.fc(pa7Var, b);
                        ys1 ys1Var2 = this.w0.a0;
                        if (ys1Var2 != null) {
                            ys1Var2.n1();
                            return;
                        }
                        return;
                    }
                    kw1 kw1Var2 = this.w0;
                    kw1Var2.D5 = b;
                    kw1Var2.F5 = pa7Var;
                    kw1Var2.x5 = new ta7(kw1Var2.h != null, kw1Var2.Z7(), we2.p0(this.w0.e));
                    kw1 kw1Var3 = this.w0;
                    kw1Var3.x5.f(kw1Var3.F5, kw1Var3.T6(pa7Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = bh4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    bm3 bm3Var = new bm3(j);
                    kw1 kw1Var4 = this.w0;
                    bm3Var.E2 = kw1Var4;
                    kw1Var4.presentFragment(bm3Var);
                }
            }
        }
    }

    @Override // bvb
    public final boolean a() {
        kw1 kw1Var;
        kw1 kw1Var2 = this.w0;
        if ((kw1Var2 != null && kw1Var2.a() == 489000) || (kw1Var = this.w0) == null) {
            return true;
        }
        if (!gi3.B(kw1Var.a()) && this.w0.Z7()) {
            return false;
        }
        wub wubVar = this.W;
        return wubVar == null || ((vd2) wubVar).getMessageObject() == null || ((vd2) this.W).getMessageObject().k == null || !((vd2) this.W).getMessageObject().k.noforwards;
    }

    public final void c0(kw1 kw1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = kw1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (r3.w9.q0 == false) goto L42;
     */
    @Override // bvb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        wub wubVar;
        kw1 kw1Var;
        TLRPC.Chat chat;
        kw1 kw1Var2 = this.w0;
        if (kw1Var2 == null || kw1Var2.a() != 489000) {
            kw1 kw1Var3 = this.w0;
            boolean z = (kw1Var3 != null && kw1Var3.Z7()) || !((wubVar = this.W) == null || ((vd2) wubVar).getMessageObject() == null || ((vd2) this.W).getMessageObject().k == null || !((vd2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (kw1Var = this.w0) != null && kw1Var.h == null) {
                wub wubVar2 = this.W;
                if (wubVar2 != null) {
                    if (((vd2) wubVar2).getMessageObject() != null && ((vd2) this.W).getMessageObject().D != 23 && !((vd2) this.W).getMessageObject().T4() && !((vd2) this.W).getMessageObject().A3() && (((vd2) this.W).getMessageObject().y2 == null || ft9.c(((vd2) this.W).getMessageObject()))) {
                        kw1Var = this.w0;
                    }
                }
                if (!kw1Var.getMessagesController().l4.B(this.w0.l6) && !bkc.C(this.w0.l6) && (!z || (chat = this.w0.e) == null || we2.B(chat))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // bvb
    public final int n() {
        kw1 kw1Var = this.w0;
        if (kw1Var == null) {
            return 0;
        }
        return kw1Var.ab;
    }

    @Override // bvb
    public final int o() {
        kw1 kw1Var = this.w0;
        if (kw1Var == null) {
            return 0;
        }
        return (int) kw1Var.R9;
    }

    @Override // bvb
    public final iwb p() {
        kw1 kw1Var = this.w0;
        if (kw1Var != null) {
            return kw1Var.Da;
        }
        return null;
    }

    @Override // bvb
    public final int s(int i) {
        return nwb.w0(i, this.w0.Da);
    }
}
