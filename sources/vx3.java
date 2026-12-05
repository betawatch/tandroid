// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vx3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ yx3 c;

    public vx3(yx3 yx3Var, int i, int i2) {
        this.c = yx3Var;
        this.a = i;
        this.b = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ld2 ld2Var;
        bw1 bw1Var;
        yx3 yx3Var = this.c;
        wr1 wr1Var = yx3Var.I;
        if (yx3Var.n) {
            int i = 0;
            while (true) {
                if (i >= wr1Var.getChildCount()) {
                    ld2Var = null;
                    break;
                }
                View childAt = wr1Var.getChildAt(i);
                if (childAt instanceof ld2) {
                    ld2Var = (ld2) childAt;
                    String W1 = ld2Var.getMessageObject().W1();
                    if (W1 == null) {
                        W1 = ld2Var.getMessageObject().k.message;
                    }
                    if (ld2Var.getPhotoImage().E() && W1 != null && ld2Var.getMessageObject().f1() == this.a) {
                        break;
                    }
                }
                i++;
            }
            if (ld2Var == null || (bw1Var = yx3Var.a) == null) {
                return;
            }
            bw1Var.ib(ld2Var);
            String W12 = ld2Var.getMessageObject().W1();
            if (!oz3.a(W12) && !"🍑".equals(W12) && !"⚰".equals(W12) && !ld2Var.getMessageObject().W3() && !ld2Var.getMessageObject().G2()) {
                try {
                    ld2Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            yx3Var.n(ld2Var, this.b, false, true);
        }
    }
}
