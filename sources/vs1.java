// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ vs1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x02 x02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = bw1Var.ua;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    bw1Var.ua.start();
                    break;
                }
                break;
            default:
                if (bw1Var.d3 == this && (x02Var = bw1Var.b1) != null && (frameLayout = bw1Var.c3) != null) {
                    x02Var.j(frameLayout, false, true);
                    break;
                }
                break;
        }
    }
}
