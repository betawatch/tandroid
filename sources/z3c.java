// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z3c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b4c b;

    public /* synthetic */ z3c(b4c b4cVar, byte b) {
        this.a = b;
        this.b = b4cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b4c b4cVar = this.b;
        switch (b) {
            case 0:
                b4cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b4cVar.h();
                b4cVar.g();
                break;
            default:
                b4cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                b4cVar.h.invalidate();
                break;
        }
    }
}
