// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wzb extends AnimatorListenerAdapter {
    public final /* synthetic */ p0c a;

    public wzb(p0c p0cVar) {
        this.a = p0cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        p0c p0cVar = this.a;
        if (p0cVar.Y0 == null) {
            p0cVar.L0[0].setVisibility(4);
        }
    }
}
