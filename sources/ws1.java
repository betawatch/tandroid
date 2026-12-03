// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ws1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;

    public /* synthetic */ ws1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y02 y02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = cw1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    cw1Var.ua.start();
                    break;
                }
                break;
            default:
                if (cw1Var.d3 == this && (y02Var = cw1Var.b1) != null && (frameLayout = cw1Var.c3) != null) {
                    y02Var.j(frameLayout, false, true);
                    break;
                }
                break;
        }
    }
}
