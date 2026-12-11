// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa2 b;

    public /* synthetic */ z92(aa2 aa2Var, byte b) {
        this.a = b;
        this.b = aa2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.R = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aa2 aa2Var = this.b;
        switch (b) {
            case 0:
                if (aa2Var.R == animator) {
                    aa2Var.getSubtitleTextView().setVisibility(4);
                    aa2Var.R = null;
                    break;
                }
                break;
            default:
                aa2Var.R = null;
                break;
        }
    }
}
