// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yx3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ by3 c;

    public yx3(by3 by3Var, int i, int i2) {
        this.c = by3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hc2 hc2Var;
        wu1 wu1Var;
        by3 by3Var = this.c;
        jr1 jr1Var = by3Var.L;
        if (by3Var.n) {
            int i = 0;
            while (true) {
                if (i >= jr1Var.getChildCount()) {
                    hc2Var = null;
                    break;
                }
                View childAt = jr1Var.getChildAt(i);
                if (childAt instanceof hc2) {
                    hc2Var = (hc2) childAt;
                    String d2 = hc2Var.getMessageObject().d2();
                    if (d2 == null) {
                        d2 = hc2Var.getMessageObject().k.message;
                    }
                    if (hc2Var.getPhotoImage().D() && d2 != null && hc2Var.getMessageObject().j1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (hc2Var == null || (wu1Var = by3Var.a) == null) {
                return;
            }
            wu1Var.tb(hc2Var);
            String d22 = hc2Var.getMessageObject().d2();
            if (!pz3.a(d22) && !"🍑".equals(d22) && !"⚰".equals(d22) && !hc2Var.getMessageObject().j4() && !hc2Var.getMessageObject().R2()) {
                try {
                    hc2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            by3Var.n(hc2Var, this.b, false, true);
        }
    }
}
