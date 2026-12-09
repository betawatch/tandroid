// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zab extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ abb b;

    public /* synthetic */ zab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                abbVar.E = 1.0f;
                abbVar.invalidate();
                abbVar.H = null;
                break;
            case 1:
                abbVar.m(((Float) abbVar.w.getAnimatedValue()).floatValue());
                abbVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                abbVar.G = null;
                break;
        }
    }
}
