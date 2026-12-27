// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x0e extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y0e b;

    public /* synthetic */ x0e(y0e y0eVar, byte b) {
        this.a = b;
        this.b = y0eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y0e y0eVar = this.b;
        switch (b) {
            case 0:
                y0eVar.b.s.setVisibility(8);
                break;
            default:
                y0eVar.b.a.setVisibility(8);
                break;
        }
    }
}
