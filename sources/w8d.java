// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w8d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8d b;

    public /* synthetic */ w8d(x8d x8dVar, byte b) {
        this.a = b;
        this.b = x8dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x8d x8dVar = this.b;
        switch (b) {
            case 0:
                x8dVar.E = null;
                break;
            default:
                x8dVar.E = null;
                break;
        }
    }
}
