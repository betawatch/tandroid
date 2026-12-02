// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vx0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx0 b;

    public /* synthetic */ vx0(wx0 wx0Var, byte b) {
        this.a = b;
        this.b = wx0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wx0 wx0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = wx0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wx0Var.h = null;
                }
                or7.e().k(100, 512);
                break;
            case 1:
                wx0Var.E = 0.0f;
                yx0 yx0Var = wx0Var.H;
                yx0Var.b.setTranslationX(0.0f);
                yx0Var.c.invalidate();
                break;
            case 2:
                yx0 yx0Var2 = wx0Var.H;
                yx0Var2.M0 = true;
                yx0Var2.b.setTranslationX(wx0Var.getMeasuredWidth());
                yx0Var2.dismiss();
                yx0Var2.c.invalidate();
                break;
            default:
                yx0 yx0Var3 = wx0Var.H;
                yx0Var3.b.setTranslationY(0.0f);
                yx0Var3.b0();
                yx0Var3.j0(yx0Var3.b.getTranslationY());
                wx0Var.invalidate();
                break;
        }
    }
}
