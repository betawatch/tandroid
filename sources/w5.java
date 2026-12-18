// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a b;

    public /* synthetic */ w5(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                a aVar = this.b;
                AnimatorSet animatorSet = aVar.T;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.T = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = aVar.T;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.T = null;
                    aVar.J.setVisibility(4);
                    break;
                }
                break;
            default:
                t3b t3bVar = aVar.n[1];
                if (t3bVar != null && t3bVar.getParent() != null) {
                    ((ViewGroup) aVar.n[1].getParent()).removeView(aVar.n[1]);
                }
                aVar.S0.C(aVar.n[1]);
                aVar.n[1] = null;
                aVar.m1 = false;
                Object[] objArr = aVar.k0;
                aVar.R((String) objArr[0], ((Integer) objArr[1]).intValue(), (Runnable) aVar.k0[2]);
                break;
        }
    }
}
