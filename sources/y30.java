// default package

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y30 implements gz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gz3
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((y40) obj).L1.setBufferedProgress(f / 1000.0f);
                break;
            case 1:
                q51 q51Var = (q51) obj;
                q51Var.p = (int) f;
                q51Var.l();
                break;
            case 2:
                if (Math.abs(f) > ((u41) obj).getWidth()) {
                    z8bVar.d();
                    break;
                }
                break;
            case 3:
                m72 m72Var = (m72) obj;
                m72Var.B0 = f;
                m72Var.B0();
                break;
            case 4:
                au4 au4Var = (au4) obj;
                float f3 = f / 1000.0f;
                pga pgaVar = au4Var.a;
                pgaVar.setPivotX(an.M(28.0f));
                pgaVar.setPivotY(an.M(28.0f));
                pgaVar.setScaleX(f3);
                pgaVar.setScaleY(f3);
                pgaVar.setAlpha(x0h.a(f3, 0.0f, 1.0f));
                au4Var.invalidate();
                break;
            case 5:
                rb6 rb6Var = (rb6) obj;
                float f4 = f / 1000.0f;
                rb6Var.i1 = f4;
                lc8 lc8Var = rb6Var.Z0;
                lc8Var.setAlpha(f4);
                lc8Var.invalidate();
                rb6Var.H0.invalidate();
                rb6Var.Y0.getTypefaceCell().setAlpha(1.0f - rb6Var.i1);
                break;
            case 6:
                mu6 mu6Var = ((xu6) obj).f0;
                if (mu6Var != null) {
                    int i = mu6.J;
                    View view = mu6Var.c;
                    ViewGroup viewGroup = mu6Var.b;
                    PointF pointF = mu6Var.H;
                    ipe.b(view, viewGroup, pointF);
                    qy4 qy4Var = mu6Var.h;
                    qy4Var.setTranslationX(pointF.x);
                    qy4Var.setTranslationY(pointF.y);
                    mu6Var.requestLayout();
                    break;
                }
                break;
            case 7:
                v08 v08Var = (v08) obj;
                boolean z = v08Var.d;
                float f5 = v08Var.b;
                if (!z ? f > f5 : f < f5) {
                    v08Var.e = true;
                    v08Var.c.d();
                    break;
                } else {
                    v08Var.a = f;
                    v08Var.g.D1();
                    break;
                }
                break;
            case 8:
                sd8 sd8Var = (sd8) obj;
                float f6 = f / 1000.0f;
                sd8Var.Z0 = f6;
                lc8 lc8Var2 = sd8Var.Q0;
                lc8Var2.setAlpha(f6);
                lc8Var2.invalidate();
                sd8Var.y0.invalidate();
                sd8Var.P0.getTypefaceCell().setAlpha(1.0f - sd8Var.Z0);
                break;
            case 9:
                ((zu7) obj).A();
                break;
            case 10:
                pj8 pj8Var = (pj8) obj;
                float f7 = f / 100.0f;
                pj8Var.b = f7;
                TextView textView = pj8Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                pj8Var.invalidate();
                break;
            case 11:
                nt8 nt8Var = (nt8) obj;
                nt8Var.f0 = f;
                nt8Var.h0 = f2;
                nt8Var.G();
                break;
            case 12:
                eu8 eu8Var = (eu8) obj;
                int M = eu8Var.e > eu8Var.f ? an.M(48.0f) : 0;
                ame ameVar = eu8Var.s.t3;
                int measuredWidth = (int) (((eu8Var.getMeasuredWidth() - an.M(16.0f)) - f) - M);
                int measuredHeight = eu8Var.getMeasuredHeight();
                ameVar.h = measuredWidth;
                ameVar.i = measuredHeight;
                View view2 = ameVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                ro3 ro3Var = (ro3) obj;
                ro3Var.H = f / 1000.0f;
                ro3Var.invalidate();
                break;
            case 14:
                ((x8a) obj).k(f);
                break;
            case 15:
                bga bgaVar = (bga) obj;
                ame ameVar2 = bgaVar.r.S;
                int measuredWidth2 = (int) (((bgaVar.getMeasuredWidth() - an.M(16.0f)) - f) - 0.0f);
                int measuredHeight2 = bgaVar.getMeasuredHeight();
                ameVar2.h = measuredWidth2;
                ameVar2.i = measuredHeight2;
                View view3 = ameVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 16:
                exa exaVar = (exa) obj;
                float f8 = f / 1000.0f;
                i5b i5bVar = exaVar.c;
                i5bVar.setAlpha(f8);
                qi9 qi9Var = exaVar.b;
                float f9 = 1.0f - f8;
                qi9Var.setAlpha(f9);
                i5bVar.setTranslationX(f9 * (-an.M(10.0f)));
                qi9Var.setTranslationX(f8 * an.M(10.0f));
                break;
            case 17:
                qqb qqbVar = (qqb) obj;
                qqbVar.g0 = f;
                qqbVar.i0 = f2;
                break;
            case 18:
                m6e m6eVar = (m6e) obj;
                m6eVar.O = f;
                m6eVar.c();
                break;
            case 19:
                h0f h0fVar = (h0f) obj;
                h0fVar.e = f;
                h0fVar.setScaleX(f);
                h0fVar.setScaleY(f);
                break;
            case 20:
                c1f c1fVar = (c1f) obj;
                c1fVar.f0 = f;
                c1fVar.O0();
                break;
            default:
                ((b1f) obj).d.setConversionWobble(f);
                break;
        }
    }
}
