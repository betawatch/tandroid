// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x79 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                g89 g89Var = (g89) obj;
                g89Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g89Var.e.setAlpha(floatValue);
                g89Var.h.setAlpha(1.0f - floatValue);
                break;
            case 1:
                a99 a99Var = (a99) obj;
                a99Var.C0 = ((Float) a99Var.z0.getAnimatedValue()).floatValue();
                rt rtVar = a99Var.T;
                if (rtVar != null) {
                    rtVar.invalidate();
                }
                a99Var.invalidate();
                break;
            case 2:
                o63 o63Var = (o63) obj;
                o63Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o63Var.setScaleX(floatValue2);
                o63Var.setScaleY(floatValue2);
                ((a99) o63Var.c).T.invalidate();
                break;
            case 3:
                ((su2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 4:
                y89 y89Var = (y89) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y89Var.J = floatValue3;
                x89 x89Var = y89Var.b;
                x89Var.setScaleY(floatValue3 * (y89Var.x ? 0.76f : 1.0f));
                x89Var.setScaleX(y89Var.J * (y89Var.x ? 0.76f : 1.0f));
                break;
            case 5:
                sf9 sf9Var = (sf9) obj;
                sf9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sf9Var.invalidateSelf();
                break;
            case 6:
                fo9 fo9Var = (fo9) obj;
                fo9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fo9Var.requestLayout();
                fo9Var.invalidate();
                break;
            case 7:
                yo9 yo9Var = (yo9) obj;
                yo9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yo9Var.t.run();
                break;
            case 8:
                op9 op9Var = (op9) obj;
                op9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = op9Var.Y;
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
                kt9 kt9Var = (kt9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kt9Var.F = floatValue4;
                jt9 jt9Var = kt9Var.a;
                jt9Var.setScaleX(1.0f - floatValue4);
                jt9Var.setScaleY(1.0f - kt9Var.F);
                kt9Var.invalidate();
                break;
            case 11:
                ((xv9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                gz9 gz9Var = (gz9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz9Var.r = floatValue5;
                gz9Var.E.setScaleX(gl.S1(0.8f, 1.0f, floatValue5));
                gz9Var.E.setScaleY(gl.S1(0.8f, 1.0f, gz9Var.r));
                gz9Var.E.setAlpha(gz9Var.r);
                gz9Var.s.invalidate();
                gz9Var.w.invalidate();
                break;
            case 13:
                rz9 rz9Var = (rz9) obj;
                rz9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rz9Var.j();
                break;
            case 14:
                ((rz9) ((yg8) obj).b).invalidate();
                break;
            case 15:
                ((wz9) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                k1a k1aVar = (k1a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k1aVar.G = floatValue6;
                k1aVar.setShown(floatValue6);
                k1aVar.b(false);
                break;
            case 17:
                SecretMediaViewer secretMediaViewer = ((v2a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                break;
            case 18:
                SecretMediaViewer secretMediaViewer2 = ((v2a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                break;
            case 19:
                ((SecretMediaViewer) ((yg8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 20:
                f3a f3aVar = (f3a) obj;
                f3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f3aVar.T) {
                    f3aVar.O.invalidate();
                    break;
                }
                break;
            case 21:
                ((y4a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 22:
                z4a z4aVar = (z4a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z4aVar.r = floatValue7;
                View view2 = z4aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    break;
                } else {
                    kk3 kk3Var = z4aVar.d;
                    if (kk3Var != null) {
                        kk3Var.invalidate();
                        break;
                    }
                }
                break;
            case 23:
                e6a e6aVar = (e6a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e6aVar.M = floatValue8;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = e6aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue8);
                stb stbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(q53.g.getInterpolation(e6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = gl.s(e6aVar.M, i, itemsCount, 4.0f);
                    stbVar.getChildAt(i).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    stbVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 24:
                ((x7a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 25:
                n8a n8aVar = (n8a) obj;
                n8aVar.r = ((Float) n8aVar.x.getAnimatedValue()).floatValue();
                n8aVar.invalidate();
                break;
            case 26:
                c9a c9aVar = (c9a) obj;
                c9aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c9aVar.e.setTranslationY(((-c9aVar.d) + c9aVar.getMeasuredHeight()) - c9aVar.w);
                break;
            case 27:
                ada adaVar = (ada) obj;
                adaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                adaVar.invalidate();
                break;
            case 28:
                ((rga) obj).l0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                mia miaVar = (mia) obj;
                jja jjaVar = miaVar.b;
                jjaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jjaVar.i1.invalidate();
                miaVar.invalidate();
                break;
        }
    }
}
