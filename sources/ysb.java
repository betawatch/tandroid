// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ysb extends AnimatorListenerAdapter {
    public final /* synthetic */ stb a;

    public ysb(stb stbVar) {
        this.a = stbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        stb stbVar = this.a;
        stbVar.L0[stbVar.Y0 != null ? (char) 0 : (char) 2].setVisibility(4);
    }
}
