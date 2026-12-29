// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x0a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ x0a(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.b0 = null;
                break;
            case 1:
                d1aVar.Y = null;
                break;
            default:
                d1aVar.s0 = null;
                break;
        }
    }
}
