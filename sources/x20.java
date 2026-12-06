// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x20 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l30 b;

    public /* synthetic */ x20(l30 l30Var, byte b) {
        this.a = b;
        this.b = l30Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.r2 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                l30Var.b2 = false;
                break;
            case 1:
                l30Var.X1.setVisibility(4);
                l30Var.Y1.setImageBitmap(null);
                l30Var.b2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
