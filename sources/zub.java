// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pub b;

    public /* synthetic */ zub(pub pubVar, byte b) {
        this.a = b;
        this.b = pubVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pub pubVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gvb gvbVar = pubVar.b;
                av9 av9Var = gvbVar.x1;
                if (av9Var != null) {
                    av9Var.b();
                    gvbVar.w.removeView(gvbVar.x1);
                }
                gvbVar.x1 = null;
                gvbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                av9 av9Var2 = pubVar.b.x1;
                if (av9Var2 != null) {
                    av9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
