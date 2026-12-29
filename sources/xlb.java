// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xlb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;

    public /* synthetic */ xlb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                lmb lmbVar = zlbVar.m0;
                lmbVar.b0 = 0.0f;
                lmbVar.V();
                break;
            default:
                lmb lmbVar2 = zlbVar.m0;
                lmbVar2.a0 = 0.0f;
                lmbVar2.d0 = 0.0f;
                lmbVar2.V();
                break;
        }
    }
}
