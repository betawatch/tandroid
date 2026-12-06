// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class wjb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mjb b;

    public /* synthetic */ wjb(mjb mjbVar, byte b) {
        this.a = b;
        this.b = mjbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mjb mjbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dkb dkbVar = mjbVar.b;
                tl9 tl9Var = dkbVar.u1;
                if (tl9Var != null) {
                    tl9Var.b();
                    dkbVar.w.removeView(dkbVar.u1);
                }
                dkbVar.u1 = null;
                dkbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                tl9 tl9Var2 = mjbVar.b.u1;
                if (tl9Var2 != null) {
                    tl9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
