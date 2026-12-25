// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z8d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b9d b;

    public /* synthetic */ z8d(b9d b9dVar, byte b) {
        this.a = b;
        this.b = b9dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b9d b9dVar = this.b;
        switch (b) {
            case 0:
                b9dVar.r = 0;
                b9dVar.invalidate();
                break;
            default:
                b9dVar.s = 0;
                b9dVar.invalidate();
                break;
        }
    }
}
