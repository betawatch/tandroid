// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yd7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ yd7(KeyEvent.Callback callback, boolean z, float f, byte b) {
        this.a = b;
        this.d = callback;
        this.b = z;
        this.c = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (!z) {
                    super/*android.app.Dialog*/.dismiss();
                    break;
                }
                break;
            default:
                bca bcaVar = (bca) callback;
                r7c r7cVar = bcaVar.e;
                bcaVar.l0 = null;
                bcaVar.m0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < r7cVar.getChildCount(); i++) {
                    r7cVar.getChildAt(i).invalidate();
                }
                r7cVar.invalidate();
                bcaVar.p();
                if (!z) {
                    float childCount = bcaVar.o0 * r7cVar.getChildCount();
                    float scrollX = bcaVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (bcaVar.n0 * r7cVar.getChildCount());
                    float measuredWidth = (childCount - bcaVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    bcaVar.p0 = (bcaVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    bcaVar.q0 = i2;
                    if (i2 < 0) {
                        bcaVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < r7cVar.getChildCount(); i3++) {
                        View childAt = r7cVar.getChildAt(i3);
                        if (childAt instanceof mmb) {
                            ((mmb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = cn.M(33.0f);
                    }
                    bcaVar.k0 = false;
                    bcaVar.getLayoutParams().height = cn.M(36.0f);
                    r7cVar.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                super.onAnimationStart(animator);
                zd7 zd7Var = ((ae7) this.d).H;
                zd7Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    zd7Var.setScaleX(f);
                    zd7Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
