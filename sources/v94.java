// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v94 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v94(uv5 uv5Var, RectF rectF) {
        this.a = (byte) 28;
        this.b = uv5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ea4 ea4Var = (ea4) obj;
                ea4Var.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ea4Var.requestLayout();
                ea4Var.invalidate();
                break;
            case 1:
                x94 x94Var = (x94) obj;
                x94Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x94Var.invalidate();
                break;
            case 2:
                ta4 ta4Var = (ta4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ta4Var.getChildCount()) {
                    ta4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 3:
                ta4 ta4Var2 = (ta4) ((ma4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ta4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < ta4Var2.getChildCount()) {
                    ta4Var2.getChildAt(i).setAlpha(min);
                    ta4Var2.getChildAt(i).setTranslationY((1.0f - ta4Var2.L) * pm.M(6.0f));
                    i++;
                }
                ta4Var2.requestLayout();
                break;
            case 4:
                oa4 oa4Var = (oa4) obj;
                oa4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oa4Var.b();
                oa4Var.invalidate();
                break;
            case 5:
                vf4 vf4Var = (vf4) obj;
                vf4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf4Var.invalidate();
                break;
            case 6:
                ((yg4) obj).f(valueAnimator);
                break;
            case 7:
                yg4 yg4Var = ((qg4) obj).F;
                yg4Var.J.invalidate();
                yg4Var.invalidate();
                break;
            case 8:
                uh4 uh4Var = (uh4) obj;
                uh4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = uh4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = uh4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 9:
                dl4 dl4Var = (dl4) obj;
                dl4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dl4Var.i();
                break;
            case 10:
                el4 el4Var = (el4) obj;
                el4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                el4Var.invalidate();
                break;
            case 11:
                ((jm4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                ((bv4) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                ((sx4) obj).E0(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 14:
                lx4 lx4Var = (lx4) obj;
                lx4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx4Var.invalidate();
                break;
            case 15:
                zx4 zx4Var = (zx4) obj;
                zx4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zx4Var.invalidateSelf();
                break;
            case 16:
                my4 my4Var = (my4) obj;
                my4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                my4Var.invalidate();
                sh4 sh4Var = my4Var.x;
                if (sh4Var != null) {
                    sh4Var.run();
                    break;
                }
                break;
            case 17:
                vb5 vb5Var = (vb5) obj;
                vb5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vb5Var.F1(true);
                vb5Var.n1.invalidate();
                vb5Var.I1.invalidate();
                break;
            case 18:
                ib5 ib5Var = (ib5) obj;
                ib5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ib5Var.a.invalidate();
                break;
            case 19:
                lb5 lb5Var = (lb5) obj;
                lb5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vb5 vb5Var2 = lb5Var.L;
                vb5Var2.I1.invalidate();
                vb5Var2.S3.invalidate();
                vb5Var2.b.invalidate();
                vb5Var2.B1();
                break;
            case 20:
                ad5 ad5Var = (ad5) obj;
                yc5 yc5Var = ad5Var.a;
                if (!ad5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ad5Var.g0 = floatValue4;
                    ad5Var.Z.setPinnedProgress(floatValue4);
                    yc5Var.setScaleX(1.0f - (ad5Var.g0 * 0.6f));
                    yc5Var.setScaleY(1.0f - (ad5Var.g0 * 0.6f));
                    if (ad5Var.b0) {
                        ad5Var.j();
                        break;
                    }
                }
                break;
            case 21:
                gd5 gd5Var = (gd5) obj;
                gd5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd5Var.d();
                break;
            case 22:
                xe5 xe5Var = (xe5) obj;
                vf0 vf0Var = xe5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = xe5Var.L ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                vf0Var.setScaleX(f4);
                vf0Var.setScaleY(f4);
                if (!xe5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                xe5Var.M = floatValue5;
                xe5Var.invalidate();
                break;
            case 23:
                yh5 yh5Var = (yh5) obj;
                yh5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                yh5Var.invalidate();
                break;
            case 24:
                kp5 kp5Var = (kp5) obj;
                kp5Var.getClass();
                kp5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 25:
                xu5 xu5Var = (xu5) obj;
                xu5Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xu5Var.b.invalidate();
                break;
            case 26:
                xu5 xu5Var2 = ((wu5) obj).e;
                xu5Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                xu5Var2.b.invalidate();
                break;
            case 27:
                ((qv5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 28:
                uv5 uv5Var = (uv5) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qv5 qv5Var = uv5Var.E;
                if (qv5Var != null) {
                    qv5Var.setProgress(floatValue6);
                }
                uv5Var.y(floatValue6);
                break;
            default:
                yx5 yx5Var = (yx5) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx5Var.s = floatValue7;
                yx5Var.d(floatValue7);
                break;
        }
    }

    public /* synthetic */ v94(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
