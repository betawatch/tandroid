// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wlb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlb b;

    public /* synthetic */ wlb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.H = 1.0f;
                xlbVar.invalidate();
                xlbVar.K = null;
                break;
            case 1:
                xlbVar.m(((Float) xlbVar.w.getAnimatedValue()).floatValue());
                xlbVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                xlbVar.J = null;
                break;
        }
    }
}
