// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x8e implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ b9e c;

    public x8e(b9e b9eVar, int i) {
        this.c = b9eVar;
        this.b = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        b9e b9eVar = this.c;
        b9eVar.R = true;
        b9eVar.n.scrollBy(0, floatValue - this.a);
        b9eVar.R = false;
        this.a = floatValue;
    }
}
