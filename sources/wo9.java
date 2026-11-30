// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo9 b;

    public /* synthetic */ wo9(zo9 zo9Var, byte b) {
        this.a = b;
        this.b = zo9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                zo9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo9Var.g();
                break;
            default:
                zo9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zo9Var.g();
                break;
        }
    }
}
