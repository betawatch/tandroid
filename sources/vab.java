// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vab extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wab b;

    public /* synthetic */ vab(wab wabVar, byte b) {
        this.a = b;
        this.b = wabVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wab wabVar = this.b;
        switch (b) {
            case 0:
                wabVar.E = 1.0f;
                wabVar.invalidate();
                wabVar.H = null;
                break;
            case 1:
                wabVar.m(((Float) wabVar.w.getAnimatedValue()).floatValue());
                wabVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                wabVar.G = null;
                break;
        }
    }
}
