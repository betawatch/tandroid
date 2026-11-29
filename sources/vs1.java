// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ vs1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v02 v02Var;
        FrameLayout frameLayout;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = zv1Var.ta;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    zv1Var.ta.start();
                    break;
                }
                break;
            default:
                if (zv1Var.d3 == this && (v02Var = zv1Var.b1) != null && (frameLayout = zv1Var.c3) != null) {
                    v02Var.j(frameLayout, false, true);
                    break;
                }
                break;
        }
    }
}
