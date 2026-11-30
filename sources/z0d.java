// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z0d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1d b;

    public /* synthetic */ z0d(a1d a1dVar, byte b) {
        this.a = b;
        this.b = a1dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a1d a1dVar = this.b;
        switch (b) {
            case 0:
                a1dVar.E = null;
                break;
            default:
                a1dVar.E = null;
                break;
        }
    }
}
