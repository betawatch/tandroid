// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zc7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ zc7(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                nba nbaVar = (nba) callback;
                y6c y6cVar = nbaVar.e;
                nbaVar.l0 = null;
                nbaVar.m0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < y6cVar.getChildCount(); i++) {
                    y6cVar.getChildAt(i).invalidate();
                }
                y6cVar.invalidate();
                nbaVar.p();
                if (!z) {
                    float childCount = nbaVar.o0 * y6cVar.getChildCount();
                    float scrollX = nbaVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (nbaVar.n0 * y6cVar.getChildCount());
                    float measuredWidth = (childCount - nbaVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    nbaVar.p0 = (nbaVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    nbaVar.q0 = i2;
                    if (i2 < 0) {
                        nbaVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < y6cVar.getChildCount(); i3++) {
                        View childAt = y6cVar.getChildAt(i3);
                        if (childAt instanceof nlb) {
                            ((nlb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = cm.M(33.0f);
                    }
                    nbaVar.k0 = false;
                    nbaVar.getLayoutParams().height = cm.M(36.0f);
                    y6cVar.requestLayout();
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
                ad7 ad7Var = ((bd7) this.d).H;
                ad7Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    ad7Var.setScaleX(f);
                    ad7Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
