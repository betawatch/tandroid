// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y47 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ y47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                g0a g0aVar = (g0a) callback;
                kub kubVar = g0aVar.e;
                g0aVar.i0 = null;
                g0aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < kubVar.getChildCount(); i++) {
                    kubVar.getChildAt(i).invalidate();
                }
                kubVar.invalidate();
                g0aVar.p();
                if (!z) {
                    float childCount = g0aVar.l0 * kubVar.getChildCount();
                    float scrollX = g0aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (g0aVar.k0 * kubVar.getChildCount());
                    float measuredWidth = (childCount - g0aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    g0aVar.m0 = (g0aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    g0aVar.n0 = i2;
                    if (i2 < 0) {
                        g0aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < kubVar.getChildCount(); i3++) {
                        View childAt = kubVar.getChildAt(i3);
                        if (childAt instanceof o9b) {
                            ((o9b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = ol.M(33.0f);
                    }
                    g0aVar.h0 = false;
                    g0aVar.getLayoutParams().height = ol.M(36.0f);
                    kubVar.requestLayout();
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
                z47 z47Var = ((a57) this.d).E;
                z47Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    z47Var.setScaleX(f);
                    z47Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
