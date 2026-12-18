// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v79 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                w79 w79Var = (w79) obj;
                float V1 = cm.V1(valueAnimator.getAnimatedFraction(), w79Var.e);
                ProfileActivity profileActivity = w79Var.n;
                g3b g3bVar = profileActivity.X0;
                if (g3bVar != null && !profileActivity.t2) {
                    float f = 1.0f - V1;
                    g3bVar.setScaleX(f);
                    profileActivity.X0.setScaleY(f);
                    profileActivity.X0.setAlpha(f);
                }
                w79Var.setScaleX(V1);
                w79Var.setScaleY(V1);
                w79Var.setAlpha(V1);
                break;
            case 1:
                z89 z89Var = (z89) obj;
                z89Var.L.E = cm.U1(z89Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                break;
            case 2:
                gb9 gb9Var = (gb9) obj;
                gb9Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gb9Var.c();
                break;
            case 3:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                d69 d69Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                d69Var.V = floatValue;
                d69Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 4:
                od9 od9Var = (od9) obj;
                od9Var.H = cm.V1(valueAnimator.getAnimatedFraction(), od9Var.I);
                od9Var.h.setTextColor(lq2.f(od9Var.H, j6c.v0(null, j6c.t6, false), j6c.v0(null, j6c.k6, false)));
                break;
            case 5:
                jf9 jf9Var = (jf9) obj;
                jf9Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf9Var.invalidate();
                break;
            case 6:
                ((tf9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                ej9 ej9Var = (ej9) obj;
                ej9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ej9Var.invalidate();
                break;
            case 8:
                pj9 pj9Var = (pj9) obj;
                pj9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pj9Var.e.setAlpha(floatValue2);
                pj9Var.h.setAlpha(1.0f - floatValue2);
                break;
            case 9:
                hk9 hk9Var = (hk9) obj;
                hk9Var.F0 = ((Float) hk9Var.C0.getAnimatedValue()).floatValue();
                gfa gfaVar = hk9Var.W;
                if (gfaVar != null) {
                    gfaVar.invalidate();
                }
                hk9Var.invalidate();
                break;
            case 10:
                g93 g93Var = (g93) obj;
                g93Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g93Var.setScaleX(floatValue3);
                g93Var.setScaleY(floatValue3);
                ((hk9) g93Var.c).W.invalidate();
                break;
            case 11:
                ((lx2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 12:
                fk9 fk9Var = (fk9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fk9Var.M = floatValue4;
                ek9 ek9Var = fk9Var.b;
                ek9Var.setScaleY(floatValue4 * (fk9Var.x ? 0.76f : 1.0f));
                ek9Var.setScaleX(fk9Var.M * (fk9Var.x ? 0.76f : 1.0f));
                break;
            case 13:
                xq9 xq9Var = (xq9) obj;
                xq9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq9Var.invalidateSelf();
                break;
            case 14:
                hz9 hz9Var = (hz9) obj;
                hz9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz9Var.requestLayout();
                hz9Var.invalidate();
                break;
            case 15:
                zz9 zz9Var = (zz9) obj;
                zz9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz9Var.t.run();
                break;
            case 16:
                p0a p0aVar = (p0a) obj;
                p0aVar.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = p0aVar.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 17:
                tn3 tn3Var = (tn3) obj;
                tn3Var.getClass();
                tn3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn3Var.g();
                break;
            case 18:
                x4a x4aVar = (x4a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x4aVar.I = floatValue5;
                w4a w4aVar = x4aVar.a;
                w4aVar.setScaleX(1.0f - floatValue5);
                w4aVar.setScaleY(1.0f - x4aVar.I);
                x4aVar.invalidate();
                break;
            case 19:
                ((q7a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                cba cbaVar = (cba) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cbaVar.r = floatValue6;
                cbaVar.H.setScaleX(cm.U1(0.8f, 1.0f, floatValue6));
                cbaVar.H.setScaleY(cm.U1(0.8f, 1.0f, cbaVar.r));
                cbaVar.H.setAlpha(cbaVar.r);
                cbaVar.s.invalidate();
                cbaVar.w.invalidate();
                break;
            case 21:
                nba nbaVar = (nba) obj;
                nbaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nbaVar.j();
                break;
            case 22:
                ((nba) ((wr8) obj).b).invalidate();
                break;
            case 23:
                ((sba) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 24:
                fda fdaVar = (fda) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fdaVar.J = floatValue7;
                fdaVar.setShown(floatValue7);
                fdaVar.b(false);
                break;
            case 25:
                SecretMediaViewer secretMediaViewer = ((pea) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                break;
            case 26:
                SecretMediaViewer secretMediaViewer2 = ((pea) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                break;
            case 27:
                ((SecretMediaViewer) ((wr8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 28:
                zea zeaVar = (zea) obj;
                zeaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (zeaVar.W) {
                    zeaVar.R.invalidate();
                    break;
                }
                break;
            default:
                ((yga) obj).e.Y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
