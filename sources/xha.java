// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xha extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zha b;

    public /* synthetic */ xha(zha zhaVar, byte b) {
        this.a = b;
        this.b = zhaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zha zhaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zhaVar.K = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                zhaVar.K = null;
                break;
            default:
                super.onAnimationEnd(animator);
                zhaVar.P = 0.0f;
                zhaVar.K = null;
                zhaVar.O = false;
                zhaVar.d(true, false);
                break;
        }
    }
}
