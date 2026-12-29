// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a88 b;

    public /* synthetic */ z78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                a88Var.K = null;
                a88Var.f.f(new kv7(this, (byte) 13));
                break;
            default:
                a88Var.f.f(new kv7(this, (byte) 14));
                break;
        }
    }
}
