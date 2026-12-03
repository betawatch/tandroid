// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class z47 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ z47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                h0a h0aVar = (h0a) callback;
                lub lubVar = h0aVar.e;
                h0aVar.i0 = null;
                h0aVar.j0 = z ? 1.0f : 0.0f;
                for (int i = 0; i < lubVar.getChildCount(); i++) {
                    lubVar.getChildAt(i).invalidate();
                }
                lubVar.invalidate();
                h0aVar.p();
                if (!z) {
                    float childCount = h0aVar.l0 * lubVar.getChildCount();
                    float scrollX = h0aVar.getScrollX();
                    float f = this.c;
                    float childCount2 = (scrollX + f) / (h0aVar.k0 * lubVar.getChildCount());
                    float measuredWidth = (childCount - h0aVar.getMeasuredWidth()) / childCount;
                    if (childCount2 > measuredWidth) {
                        f = 0.0f;
                        childCount2 = measuredWidth;
                    }
                    float f2 = childCount * childCount2;
                    if (f2 - f < 0.0f) {
                        f2 = f;
                    }
                    h0aVar.m0 = (h0aVar.getScrollX() + f) - f2;
                    int i2 = (int) (f2 - f);
                    h0aVar.n0 = i2;
                    if (i2 < 0) {
                        h0aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < lubVar.getChildCount(); i3++) {
                        View childAt = lubVar.getChildAt(i3);
                        if (childAt instanceof p9b) {
                            ((p9b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = ol.M(33.0f);
                    }
                    h0aVar.h0 = false;
                    h0aVar.getLayoutParams().height = ol.M(36.0f);
                    lubVar.requestLayout();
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
                a57 a57Var = ((b57) this.d).E;
                a57Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    a57Var.setScaleX(f);
                    a57Var.setScaleY(f);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
