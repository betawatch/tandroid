// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zub extends AnimatorListenerAdapter {
    public final /* synthetic */ svb a;

    public zub(svb svbVar) {
        this.a = svbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        svb svbVar = this.a;
        if (svbVar.Y0 == null) {
            svbVar.L0[0].setVisibility(4);
        }
    }
}
