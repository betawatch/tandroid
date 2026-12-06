// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zx3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cy3 c;

    public zx3(cy3 cy3Var, int i, int i2) {
        this.c = cy3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qd2 qd2Var;
        gw1 gw1Var;
        cy3 cy3Var = this.c;
        cs1 cs1Var = cy3Var.I;
        if (cy3Var.n) {
            int i = 0;
            while (true) {
                if (i >= cs1Var.getChildCount()) {
                    qd2Var = null;
                    break;
                }
                View childAt = cs1Var.getChildAt(i);
                if (childAt instanceof qd2) {
                    qd2Var = (qd2) childAt;
                    String W1 = qd2Var.getMessageObject().W1();
                    if (W1 == null) {
                        W1 = qd2Var.getMessageObject().k.message;
                    }
                    if (qd2Var.getPhotoImage().E() && W1 != null && qd2Var.getMessageObject().f1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (qd2Var == null || (gw1Var = cy3Var.a) == null) {
                return;
            }
            gw1Var.ib(qd2Var);
            String W12 = qd2Var.getMessageObject().W1();
            if (!sz3.a(W12) && !"🍑".equals(W12) && !"⚰".equals(W12) && !qd2Var.getMessageObject().W3() && !qd2Var.getMessageObject().G2()) {
                try {
                    qd2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            cy3Var.n(qd2Var, this.b, false, true);
        }
    }
}
