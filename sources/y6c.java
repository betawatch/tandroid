// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y6c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c7c b;

    public /* synthetic */ y6c(c7c c7cVar, byte b) {
        this.a = b;
        this.b = c7cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c7c c7cVar = this.b;
        switch (b) {
            case 0:
                c7cVar.w = 0;
                c7cVar.n.setVisibility(8);
                break;
            case 1:
                c7cVar.w = 0;
                break;
            default:
                c7cVar.G.setVisibility(8);
                break;
        }
    }
}
