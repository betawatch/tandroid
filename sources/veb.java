// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class veb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ leb b;

    public /* synthetic */ veb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                cfb cfbVar = lebVar.b;
                bh9 bh9Var = cfbVar.u1;
                if (bh9Var != null) {
                    bh9Var.b();
                    cfbVar.w.removeView(cfbVar.u1);
                }
                cfbVar.u1 = null;
                cfbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                bh9 bh9Var2 = lebVar.b.u1;
                if (bh9Var2 != null) {
                    bh9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
