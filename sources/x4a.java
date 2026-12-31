// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x4a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z4a b;

    public /* synthetic */ x4a(z4a z4aVar, byte b) {
        this.a = b;
        this.b = z4aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                z4aVar.K = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                z4aVar.K = null;
                break;
            default:
                super.onAnimationEnd(animator);
                z4aVar.P = 0.0f;
                z4aVar.K = null;
                z4aVar.O = false;
                z4aVar.d(true, false);
                break;
        }
    }
}
