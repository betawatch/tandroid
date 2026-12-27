// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xkb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ykb b;

    public /* synthetic */ xkb(ykb ykbVar, byte b) {
        this.a = b;
        this.b = ykbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ykb ykbVar = this.b;
        switch (b) {
            case 0:
                ykbVar.H = 1.0f;
                ykbVar.invalidate();
                ykbVar.K = null;
                break;
            case 1:
                ykbVar.m(((Float) ykbVar.w.getAnimatedValue()).floatValue());
                ykbVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                ykbVar.J = null;
                break;
        }
    }
}
