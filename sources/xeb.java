// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xeb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ peb b;

    public /* synthetic */ xeb(peb pebVar, byte b) {
        this.a = b;
        this.b = pebVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        peb pebVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                efb efbVar = pebVar.b;
                zi9 zi9Var = efbVar.x1;
                if (zi9Var != null) {
                    zi9Var.b();
                    efbVar.w.removeView(efbVar.x1);
                }
                efbVar.x1 = null;
                efbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                zi9 zi9Var2 = pebVar.b.x1;
                if (zi9Var2 != null) {
                    zi9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
