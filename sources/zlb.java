// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class zlb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bmb b;

    public /* synthetic */ zlb(bmb bmbVar, byte b) {
        this.a = b;
        this.b = bmbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bmb bmbVar = this.b;
        switch (b) {
            case 0:
                nmb nmbVar = bmbVar.j0;
                nmbVar.Y = 0.0f;
                nmbVar.V();
                break;
            default:
                nmb nmbVar2 = bmbVar.j0;
                nmbVar2.X = 0.0f;
                nmbVar2.a0 = 0.0f;
                nmbVar2.V();
                break;
        }
    }
}
