// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wve implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yve b;

    public /* synthetic */ wve(yve yveVar, byte b) {
        this.a = b;
        this.b = yveVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yve yveVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yveVar.a.setStyleMorphProgress(floatValue);
                yveVar.x = floatValue;
                yveVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yveVar.s = floatValue2;
                yveVar.x = floatValue2;
                yveVar.requestLayout();
                yveVar.invalidate();
                break;
        }
    }
}
