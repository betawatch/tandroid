// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wcb b;

    public /* synthetic */ vcb(wcb wcbVar, byte b) {
        this.a = b;
        this.b = wcbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wcb wcbVar = this.b;
        switch (b) {
            case 0:
                wcbVar.s.setVisibility(8);
                break;
            case 1:
                wcbVar.s.setVisibility(8);
                break;
            default:
                wcbVar.s.setVisibility(8);
                break;
        }
    }
}
