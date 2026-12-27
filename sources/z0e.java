// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z0e extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1e b;

    public /* synthetic */ z0e(d1e d1eVar, byte b) {
        this.a = b;
        this.b = d1eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d1e d1eVar = this.b;
        switch (b) {
            case 0:
                d1eVar.w = 0;
                d1eVar.n.setVisibility(8);
                break;
            case 1:
                d1eVar.w = 0;
                break;
            default:
                d1eVar.J.setVisibility(8);
                break;
        }
    }
}
