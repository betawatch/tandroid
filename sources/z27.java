// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z27 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ z27(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                px9 px9Var = (px9) callback;
                qrb qrbVar = px9Var.e;
                px9Var.i0 = null;
                px9Var.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < qrbVar.getChildCount(); i++) {
                    qrbVar.getChildAt(i).invalidate();
                }
                qrbVar.invalidate();
                px9Var.p();
                if (!z) {
                    float childCount = px9Var.l0 * qrbVar.getChildCount();
                    float scrollX = px9Var.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (px9Var.k0 * qrbVar.getChildCount());
                    float measuredWidth = (childCount - px9Var.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    px9Var.m0 = (px9Var.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    px9Var.n0 = i2;
                    if (i2 < 0) {
                        px9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < qrbVar.getChildCount(); i3++) {
                        View childAt = qrbVar.getChildAt(i3);
                        if (childAt instanceof r6b) {
                            ((r6b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = hm.L(33.0f);
                    }
                    px9Var.h0 = false;
                    px9Var.getLayoutParams().height = hm.L(36.0f);
                    qrbVar.requestLayout();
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
                a37 a37Var = ((b37) this.d).E;
                a37Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    a37Var.setScaleX(f);
                    a37Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
