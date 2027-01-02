// default package

import android.animation.ValueAnimator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vsa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xsa b;

    public /* synthetic */ vsa(xsa xsaVar, byte b) {
        this.a = b;
        this.b = xsaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xsa xsaVar = this.b;
        switch (b) {
            case 0:
                xsaVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xsaVar.d(xsaVar.f0);
                break;
            case 1:
                float y = b50.y((float) Math.pow((r5 * 2.0f) - 2.0f, 2.0d), 0.075f, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
                xsaVar.E0 = y;
                FrameLayout frameLayout = xsaVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(xsaVar.E0);
                xsaVar.invalidate();
                break;
            default:
                xsaVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xsaVar.d(xsaVar.f0);
                break;
        }
    }
}
