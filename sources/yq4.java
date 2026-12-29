// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yq4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr4 b;

    public /* synthetic */ yq4(cr4 cr4Var, byte b) {
        this.a = b;
        this.b = cr4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ex7.f(t9f.w0).d(new al4(this, (byte) 12));
                break;
            default:
                ex7.f(t9f.w0).d(new al4(this, (byte) 13));
                break;
        }
    }
}
