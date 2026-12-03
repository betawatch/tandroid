// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yk3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ sl3 d;

    public yk3(sl3 sl3Var, float f, boolean z, float f2) {
        this.d = sl3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int T1 = (int) pl.T1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = T1 - this.a;
        this.a = T1;
        sl3 sl3Var = this.d;
        sl3Var.f0[0].a.scrollBy(0, i);
        View view = sl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
