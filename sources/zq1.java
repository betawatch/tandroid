// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zq1 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ zq1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        wr1 wr1Var;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                r rVar = zv1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    zv1Var.q3.m();
                    zv1Var.q3.setVisibility(4);
                    break;
                }
                break;
            case 1:
                zv1Var.Y9 = hm.L(30.0f);
                zv1Var.O7();
                break;
            case 2:
                if (zv1Var.fragmentView != null && (wr1Var = zv1Var.A0) != null) {
                    wr1Var.invalidate();
                    zv1Var.fragmentView.invalidate();
                    break;
                }
                break;
            case 3:
                zv1Var.R.setVisibility(4);
                break;
            case 4:
                if (animator.equals(zv1Var.v3)) {
                    zv1Var.v3 = null;
                    break;
                }
                break;
            case 5:
                if (animator.equals(zv1Var.v3)) {
                    zv1Var.v3 = null;
                    break;
                }
                break;
            case 6:
                if (animator.equals(zv1Var.w3)) {
                    zv1Var.x3 = 1.0f;
                    zv1Var.Uc();
                    zv1Var.w3 = null;
                    break;
                }
                break;
            case 7:
                if (animator.equals(zv1Var.w3)) {
                    zv1Var.x3 = 0.0f;
                    zv1Var.Uc();
                    zv1Var.w3 = null;
                    break;
                }
                break;
            case 8:
                zv1Var.h5 = null;
                break;
            case 9:
                zv1Var.cb = 1.0f;
                zv1Var.a0.setVisibility(4);
                zv1Var.d1.setVisibility(4);
                zv1Var.O7();
                break;
            default:
                zv1Var.cb = 0.0f;
                zv1Var.O7();
                break;
        }
    }
}
