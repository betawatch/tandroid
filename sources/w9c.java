// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class w9c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x9c b;

    public /* synthetic */ w9c(x9c x9cVar, byte b) {
        this.a = b;
        this.b = x9cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x9c x9cVar = this.b;
        switch (b) {
            case 0:
                x9cVar.b.s.setVisibility(8);
                break;
            default:
                x9cVar.b.a.setVisibility(8);
                break;
        }
    }
}
