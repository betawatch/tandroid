// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zsb extends AnimatorListenerAdapter {
    public final /* synthetic */ stb a;

    public zsb(stb stbVar) {
        this.a = stbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        stb stbVar = this.a;
        if (stbVar.Y0 == null) {
            stbVar.L0[0].setVisibility(4);
        }
    }
}
