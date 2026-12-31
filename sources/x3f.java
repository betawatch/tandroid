// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x3f extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4f b;

    public /* synthetic */ x3f(a4f a4fVar, byte b) {
        this.a = b;
        this.b = a4fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a4f a4fVar = this.b;
        switch (b) {
            case 0:
                a4fVar.w = 0;
                a4fVar.n.setVisibility(8);
                break;
            case 1:
                a4fVar.w = 0;
                break;
            default:
                a4fVar.J.setVisibility(8);
                break;
        }
    }
}
