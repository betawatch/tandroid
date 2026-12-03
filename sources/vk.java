// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vk implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vk(Object obj, Object obj2, Object obj3, byte b) {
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
                pc2 pc2Var = (pc2) obj3;
                td2 td2Var = (td2) obj2;
                md2 md2Var = (md2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                boolean z = pc2Var.l;
                int i2 = pc2Var.s;
                if (z) {
                    td2Var.h0 = (-i2) * floatValue2;
                    td2Var.i0 = (-pc2Var.t) * floatValue2;
                    td2Var.k0 = (-pc2Var.u) * floatValue2;
                    td2Var.j0 = (-pc2Var.v) * floatValue2;
                } else {
                    td2Var.h0 = ((-i2) * floatValue2) - md2Var.getAnimationOffsetX();
                    td2Var.i0 = ((-pc2Var.t) * floatValue2) - md2Var.getAnimationOffsetX();
                    td2Var.k0 = ((-pc2Var.u) * floatValue2) - md2Var.getTranslationY();
                    td2Var.j0 = ((-pc2Var.v) * floatValue2) - md2Var.getTranslationY();
                }
                md2Var.invalidate();
                break;
            case 2:
                u26 u26Var = (u26) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                ViewGroup viewGroup2 = (ViewGroup) obj;
                u26Var.c1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u26Var.Z0.invalidate();
                u26Var.W0.invalidate();
                u26Var.X0.invalidate();
                while (i < u26Var.Z0.getChildCount()) {
                    u26Var.Z0.getChildAt(i).setAlpha(((i == u26Var.b1 ? u26Var.c1 : i == u26Var.a1 ? 1.0f - u26Var.c1 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation = k63.f.getInterpolation(u26Var.c1);
                if (viewGroup != null && viewGroup2 != null) {
                    float f = 1.0f - interpolation;
                    float f2 = (f * 0.4f) + 0.6f;
                    viewGroup.setScaleX(f2);
                    viewGroup.setScaleY(f2);
                    viewGroup.setTranslationY((Math.min(interpolation, 0.25f) * pl.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(interpolation, 0.25f) / 0.25f));
                    float f3 = (interpolation * 0.4f) + 0.6f;
                    viewGroup2.setScaleX(f3);
                    viewGroup2.setScaleY(f3);
                    viewGroup2.setTranslationY((Math.min(f, 0.25f) * (-pl.M(16.0f))) / 0.25f);
                    viewGroup2.setAlpha(1.0f - (Math.min(f, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 3:
                c28 c28Var = (c28) obj3;
                ViewGroup viewGroup3 = (ViewGroup) obj2;
                ViewGroup viewGroup4 = (ViewGroup) obj;
                c28Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c28Var.Q0.invalidate();
                c28Var.N0.invalidate();
                c28Var.O0.invalidate();
                while (i < c28Var.Q0.getChildCount()) {
                    c28Var.Q0.getChildAt(i).setAlpha(((i == c28Var.T0 ? c28Var.U0 : i == c28Var.S0 ? 1.0f - c28Var.U0 : 0.0f) * 0.4f) + 0.6f);
                    i++;
                }
                float interpolation2 = k63.f.getInterpolation(c28Var.U0);
                if (viewGroup3 != null && viewGroup4 != null) {
                    float f4 = 1.0f - interpolation2;
                    float f5 = (f4 * 0.4f) + 0.6f;
                    viewGroup3.setScaleX(f5);
                    viewGroup3.setScaleY(f5);
                    viewGroup3.setTranslationY((Math.min(interpolation2, 0.25f) * pl.M(16.0f)) / 0.25f);
                    viewGroup3.setAlpha(1.0f - (Math.min(interpolation2, 0.25f) / 0.25f));
                    float f6 = (interpolation2 * 0.4f) + 0.6f;
                    viewGroup4.setScaleX(f6);
                    viewGroup4.setScaleY(f6);
                    viewGroup4.setTranslationY((Math.min(f4, 0.25f) * (-pl.M(16.0f))) / 0.25f);
                    viewGroup4.setAlpha(1.0f - (Math.min(f4, 0.25f) / 0.25f));
                    break;
                }
                break;
            case 4:
                boolean[] zArr = (boolean[]) obj;
                ob8 ob8Var = ((sa8) obj3).a;
                ob8Var.p3 = ((Float) ((ValueAnimator) obj2).getAnimatedValue()).floatValue();
                ob8Var.invalidate();
                if (ob8Var.p3 > 0.8f && !zArr[0]) {
                    zArr[0] = true;
                    ob8Var.k3 = true;
                    try {
                        ob8Var.performHapticFeedback(3);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 5:
                yq8 yq8Var = (yq8) obj3;
                vq8 vq8Var = (vq8) obj2;
                PremiumPreviewFragment premiumPreviewFragment = yq8Var.n;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vq8Var.setAlpha(floatValue3);
                vq8Var.setScaleX(floatValue3);
                vq8Var.setScaleY(floatValue3);
                float animatedFraction = ((ValueAnimator) obj).getAnimatedFraction();
                while (i < premiumPreviewFragment.V.getChildCount()) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != yq8Var.e) {
                        childAt.setTranslationY((vq8Var.getMeasuredHeight() * animatedFraction) + (childAt == yq8Var.c ? 0.0f - (pl.M(15.0f) * animatedFraction) : (pl.M(8.0f) * animatedFraction) + 0.0f));
                    }
                    i++;
                }
                break;
            case 6:
                irb irbVar = (irb) obj3;
                irbVar.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((os1) obj2).getEditField().setAlpha(irbVar.a);
                ((v77) obj).invalidate();
                break;
            default:
                lzb lzbVar = (lzb) obj3;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) obj2;
                tm2 tm2Var = (tm2) obj;
                lzbVar.getClass();
                if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 0.5f && !atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                    lzbVar.setDrawable(tm2Var);
                    break;
                }
                break;
        }
    }
}
