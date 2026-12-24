// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class xvb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zvb b;

    public /* synthetic */ xvb(zvb zvbVar, byte b) {
        this.a = b;
        this.b = zvbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zvb zvbVar = this.b;
        switch (b) {
            case 0:
                lwb lwbVar = zvbVar.m0;
                lwbVar.b0 = 0.0f;
                lwbVar.V();
                break;
            default:
                lwb lwbVar2 = zvbVar.m0;
                lwbVar2.a0 = 0.0f;
                lwbVar2.d0 = 0.0f;
                lwbVar2.V();
                break;
        }
    }
}
