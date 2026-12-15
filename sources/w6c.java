// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w6c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x6c b;

    public /* synthetic */ w6c(x6c x6cVar, byte b) {
        this.a = b;
        this.b = x6cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x6c x6cVar = this.b;
        switch (b) {
            case 0:
                x6cVar.b.s.setVisibility(8);
                break;
            default:
                x6cVar.b.a.setVisibility(8);
                break;
        }
    }
}
