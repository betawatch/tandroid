// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w2c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3c b;

    public /* synthetic */ w2c(e3c e3cVar, byte b) {
        this.a = b;
        this.b = e3cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e3c e3cVar = this.b;
        switch (b) {
            case 0:
                if (e3cVar.b0 == animator) {
                    e3cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (e3cVar.k0 == animator) {
                    e3cVar.k0 = null;
                }
                e3cVar.b(1.0f);
                break;
            default:
                if (e3cVar.K == animator) {
                    e3cVar.K = null;
                    break;
                }
                break;
        }
    }
}
