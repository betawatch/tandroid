// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vl(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ImageView imageView = (ImageView) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                Drawable drawable = (Drawable) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float abs = Math.abs(floatValue - 0.5f) + 0.5f;
                imageView.setScaleX(abs);
                imageView.setScaleY(abs);
                if (floatValue >= 0.5f && !atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    imageView.setImageDrawable(drawable);
                    break;
                }
                break;
            case 1:
                ib2 ib2Var = (ib2) obj3;
                nc2 nc2Var = (nc2) obj2;
                hc2 hc2Var = (hc2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = ib2Var.l;
                int i2 = ib2Var.s;
                if (z) {
                    nc2Var.h0 = (-i2) * floatValue2;
                    nc2Var.i0 = (-ib2Var.t) * floatValue2;
                    nc2Var.k0 = (-ib2Var.u) * floatValue2;
                    nc2Var.j0 = (-ib2Var.v) * floatValue2;
                } else {
                    nc2Var.h0 = ((-i2) * floatValue2) - hc2Var.getAnimationOffsetX();
                    nc2Var.i0 = ((-ib2Var.t) * floatValue2) - hc2Var.getAnimationOffsetX();
                    nc2Var.k0 = ((-ib2Var.u) * floatValue2) - hc2Var.getTranslationY();
                    nc2Var.j0 = ((-ib2Var.v) * floatValue2) - hc2Var.getTranslationY();
                }
                hc2Var.invalidate();
                break;
            case 2:
                j26 j26Var = (j26) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                j26Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j26Var.J0.invalidate();
                j26Var.G0.invalidate();
                j26Var.H0.invalidate();
                while (i < j26Var.J0.getChildCount()) {
                    j26Var.J0.getChildAt(i).setAlpha(((i == j26Var.L0 ? j26Var.M0 : i == j26Var.K0 ? 1.0f - j26Var.M0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = t43.f.getInterpolation(j26Var.M0);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * pm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-pm.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                g38 g38Var = (g38) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                g38Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g38Var.A0.invalidate();
                g38Var.x0.invalidate();
                g38Var.y0.invalidate();
                while (i < g38Var.A0.getChildCount()) {
                    g38Var.A0.getChildAt(i).setAlpha(((i == g38Var.D0 ? g38Var.E0 : i == g38Var.C0 ? 1.0f - g38Var.E0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = t43.f.getInterpolation(g38Var.E0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * pm.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-pm.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                xb8 xb8Var = ((db8) obj3).a;
                xb8Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                xb8Var.invalidate();
                if (xb8Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    xb8Var.U2 = true;
                    try {
                        xb8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                zq8 zq8Var = (zq8) obj3;
                xq8 xq8Var = (xq8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = zq8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq8Var.setAlpha(floatValue3);
                xq8Var.setScaleX(floatValue3);
                xq8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != zq8Var.e) {
                        childAt.setTranslationY((xq8Var.getMeasuredHeight() * animatedFraction) + (childAt == zq8Var.c ? 0.0f - (pm.M(15.0f) * animatedFraction) : (pm.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                jse jseVar = (jse) obj3;
                jseVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((xr1) obj2).getEditField().setAlpha(jseVar.a);
                ((e77) obj).invalidate();
                break;
            default:
                o0f o0fVar = (o0f) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                jl2 jl2Var = (jl2) obj;
                o0fVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    o0fVar.setDrawable(jl2Var);
                    break;
                }
                break;
        }
    }
}
