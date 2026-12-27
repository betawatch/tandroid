// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xvb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nvb b;

    public /* synthetic */ xvb(nvb nvbVar, byte b) {
        this.a = b;
        this.b = nvbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nvb nvbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ewb ewbVar = nvbVar.b;
                zv9 zv9Var = ewbVar.x1;
                if (zv9Var != null) {
                    zv9Var.b();
                    ewbVar.w.removeView(ewbVar.x1);
                }
                ewbVar.x1 = null;
                ewbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                zv9 zv9Var2 = nvbVar.b.x1;
                if (zv9Var2 != null) {
                    zv9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
