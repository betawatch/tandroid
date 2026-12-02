// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xk3 implements ValueAnimator.AnimatorUpdateListener {
    public int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ rl3 d;

    public xk3(rl3 rl3Var, float f, boolean z, float f2) {
        this.d = rl3Var;
        this.b = f;
        this.c = f2;
        this.a = (int) f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((Float) valueAnimator.getAnimatedValue()).getClass();
        int S1 = (int) ol.S1(this.b, this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        int i = S1 - this.a;
        this.a = S1;
        rl3 rl3Var = this.d;
        rl3Var.f0[0].a.scrollBy(0, i);
        View view = rl3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }
}
