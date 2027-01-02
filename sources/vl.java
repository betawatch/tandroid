// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                na2 na2Var = (na2) obj3;
                tb2 tb2Var = (tb2) obj2;
                nb2 nb2Var = (nb2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = na2Var.l;
                int i2 = na2Var.s;
                if (z) {
                    tb2Var.h0 = (-i2) * floatValue2;
                    tb2Var.i0 = (-na2Var.t) * floatValue2;
                    tb2Var.k0 = (-na2Var.u) * floatValue2;
                    tb2Var.j0 = (-na2Var.v) * floatValue2;
                } else {
                    tb2Var.h0 = ((-i2) * floatValue2) - nb2Var.getAnimationOffsetX();
                    tb2Var.i0 = ((-na2Var.t) * floatValue2) - nb2Var.getAnimationOffsetX();
                    tb2Var.k0 = ((-na2Var.u) * floatValue2) - nb2Var.getTranslationY();
                    tb2Var.j0 = ((-na2Var.v) * floatValue2) - nb2Var.getTranslationY();
                }
                nb2Var.invalidate();
                break;
            case 2:
                g06 g06Var = (g06) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                g06Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g06Var.J0.invalidate();
                g06Var.G0.invalidate();
                g06Var.H0.invalidate();
                while (i < g06Var.J0.getChildCount()) {
                    g06Var.J0.getChildAt(i).setAlpha(((i == g06Var.L0 ? g06Var.M0 : i == g06Var.K0 ? 1.0f - g06Var.M0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = q33.f.getInterpolation(g06Var.M0);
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
                q08 q08Var = (q08) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                q08Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q08Var.A0.invalidate();
                q08Var.x0.invalidate();
                q08Var.y0.invalidate();
                while (i < q08Var.A0.getChildCount()) {
                    q08Var.A0.getChildAt(i).setAlpha(((i == q08Var.D0 ? q08Var.E0 : i == q08Var.C0 ? 1.0f - q08Var.E0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = q33.f.getInterpolation(q08Var.E0);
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
                f98 f98Var = ((h88) obj3).a;
                f98Var.Z2 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                f98Var.invalidate();
                if (f98Var.Z2 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    f98Var.U2 = true;
                    try {
                        f98Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                yn8 yn8Var = (yn8) obj3;
                wn8 wn8Var = (wn8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = yn8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn8Var.setAlpha(floatValue3);
                wn8Var.setScaleX(floatValue3);
                wn8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.Y.getChildCount()) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != yn8Var.e) {
                        childAt.setTranslationY((wn8Var.getMeasuredHeight() * animatedFraction) + (childAt == yn8Var.c ? 0.0f - (pm.M(15.0f) * animatedFraction) : (pm.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                ose oseVar = (ose) obj3;
                oseVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((pr1) obj2).getEditField().setAlpha(oseVar.a);
                ((s47) obj).invalidate();
                break;
            default:
                s0f s0fVar = (s0f) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                nk2 nk2Var = (nk2) obj;
                s0fVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    s0fVar.setDrawable(nk2Var);
                    break;
                }
                break;
        }
    }
}
