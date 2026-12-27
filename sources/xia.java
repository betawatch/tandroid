// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xia extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zia b;

    public /* synthetic */ xia(zia ziaVar, byte b) {
        this.a = b;
        this.b = ziaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zia ziaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ziaVar.K = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                ziaVar.K = null;
                break;
            default:
                super.onAnimationEnd(animator);
                ziaVar.P = 0.0f;
                ziaVar.K = null;
                ziaVar.O = false;
                ziaVar.d(true, false);
                break;
        }
    }
}
