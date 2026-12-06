// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y7a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a8a b;

    public /* synthetic */ y7a(a8a a8aVar, byte b) {
        this.a = b;
        this.b = a8aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a8a a8aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                a8aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                a8aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                a8aVar.O = 0.0f;
                a8aVar.J = null;
                a8aVar.N = false;
                a8aVar.d(true, false);
                break;
        }
    }
}
