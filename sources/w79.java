// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w79 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f89 f89Var = (f89) obj;
                f89Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f89Var.e.setAlpha(floatValue);
                f89Var.h.setAlpha(1.0f - floatValue);
                break;
            case 1:
                y89 y89Var = (y89) obj;
                y89Var.C0 = ((Float) y89Var.z0.getAnimatedValue()).floatValue();
                rt rtVar = y89Var.T;
                if (rtVar != null) {
                    rtVar.invalidate();
                }
                y89Var.invalidate();
                break;
            case 2:
                o63 o63Var = (o63) obj;
                o63Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o63Var.setScaleX(floatValue2);
                o63Var.setScaleY(floatValue2);
                ((y89) o63Var.c).T.invalidate();
                break;
            case 3:
                ((su2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 4:
                w89 w89Var = (w89) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w89Var.J = floatValue3;
                v89 v89Var = w89Var.b;
                v89Var.setScaleY(floatValue3 * (w89Var.x ? 0.76f : 1.0f));
                v89Var.setScaleX(w89Var.J * (w89Var.x ? 0.76f : 1.0f));
                break;
            case 5:
                rf9 rf9Var = (rf9) obj;
                rf9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rf9Var.invalidateSelf();
                break;
            case 6:
                eo9 eo9Var = (eo9) obj;
                eo9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eo9Var.requestLayout();
                eo9Var.invalidate();
                break;
            case 7:
                wo9 wo9Var = (wo9) obj;
                wo9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo9Var.t.run();
                break;
            case 8:
                mp9 mp9Var = (mp9) obj;
                mp9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = mp9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 9:
                qj3 qj3Var = (qj3) obj;
                qj3Var.getClass();
                qj3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj3Var.g();
                break;
            case 10:
                jt9 jt9Var = (jt9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jt9Var.F = floatValue4;
                it9 it9Var = jt9Var.a;
                it9Var.setScaleX(1.0f - floatValue4);
                it9Var.setScaleY(1.0f - jt9Var.F);
                jt9Var.invalidate();
                break;
            case 11:
                ((wv9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                fz9 fz9Var = (fz9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fz9Var.r = floatValue5;
                fz9Var.E.setScaleX(gl.S1(0.8f, 1.0f, floatValue5));
                fz9Var.E.setScaleY(gl.S1(0.8f, 1.0f, fz9Var.r));
                fz9Var.E.setAlpha(fz9Var.r);
                fz9Var.s.invalidate();
                fz9Var.w.invalidate();
                break;
            case 13:
                qz9 qz9Var = (qz9) obj;
                qz9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qz9Var.j();
                break;
            case 14:
                ((qz9) ((xg8) obj).b).invalidate();
                break;
            case 15:
                ((vz9) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                j1a j1aVar = (j1a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j1aVar.G = floatValue6;
                j1aVar.setShown(floatValue6);
                j1aVar.b(false);
                break;
            case 17:
                SecretMediaViewer secretMediaViewer = ((u2a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                break;
            case 18:
                SecretMediaViewer secretMediaViewer2 = ((u2a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                break;
            case 19:
                ((SecretMediaViewer) ((xg8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 20:
                e3a e3aVar = (e3a) obj;
                e3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (e3aVar.T) {
                    e3aVar.O.invalidate();
                    break;
                }
                break;
            case 21:
                ((x4a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 22:
                y4a y4aVar = (y4a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y4aVar.r = floatValue7;
                View view2 = y4aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    break;
                } else {
                    kk3 kk3Var = y4aVar.d;
                    if (kk3Var != null) {
                        kk3Var.invalidate();
                        break;
                    }
                }
                break;
            case 23:
                d6a d6aVar = (d6a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d6aVar.M = floatValue8;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = d6aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue8);
                qtb qtbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(q53.g.getInterpolation(d6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = gl.s(d6aVar.M, i, itemsCount, 4.0f);
                    qtbVar.getChildAt(i).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    qtbVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 24:
                ((w7a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 25:
                m8a m8aVar = (m8a) obj;
                m8aVar.r = ((Float) m8aVar.x.getAnimatedValue()).floatValue();
                m8aVar.invalidate();
                break;
            case 26:
                b9a b9aVar = (b9a) obj;
                b9aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b9aVar.e.setTranslationY(((-b9aVar.d) + b9aVar.getMeasuredHeight()) - b9aVar.w);
                break;
            case 27:
                zca zcaVar = (zca) obj;
                zcaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zcaVar.invalidate();
                break;
            case 28:
                ((qga) obj).k0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                lia liaVar = (lia) obj;
                ija ijaVar = liaVar.b;
                ijaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ijaVar.i1.invalidate();
                liaVar.invalidate();
                break;
        }
    }
}
