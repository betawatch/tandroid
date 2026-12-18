// default package

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z20 implements ey3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ey3
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((z30) obj).L1.setBufferedProgress(f / 1000.0f);
                break;
            case 1:
                w41 w41Var = (w41) obj;
                w41Var.p = (int) f;
                w41Var.l();
                break;
            case 2:
                if (Math.abs(f) > ((a41) obj).getWidth()) {
                    j7bVar.d();
                    break;
                }
                break;
            case 3:
                w62 w62Var = (w62) obj;
                w62Var.B0 = f;
                w62Var.B0();
                break;
            case 4:
                bt4 bt4Var = (bt4) obj;
                float f3 = f / 1000.0f;
                gfa gfaVar = bt4Var.a;
                gfaVar.setPivotX(cm.M(28.0f));
                gfaVar.setPivotY(cm.M(28.0f));
                gfaVar.setScaleX(f3);
                gfaVar.setScaleY(f3);
                gfaVar.setAlpha(dff.a(f3, 0.0f, 1.0f));
                bt4Var.invalidate();
                break;
            case 5:
                ra6 ra6Var = (ra6) obj;
                float f4 = f / 1000.0f;
                ra6Var.h1 = f4;
                bb8 bb8Var = ra6Var.Z0;
                bb8Var.setAlpha(f4);
                bb8Var.invalidate();
                ra6Var.H0.invalidate();
                ra6Var.Y0.getTypefaceCell().setAlpha(1.0f - ra6Var.h1);
                break;
            case 6:
                it6 it6Var = ((ut6) obj).f0;
                if (it6Var != null) {
                    int i = it6.J;
                    View view = it6Var.c;
                    ViewGroup viewGroup = it6Var.b;
                    PointF pointF = it6Var.H;
                    s3d.b(view, viewGroup, pointF);
                    sx4 sx4Var = it6Var.h;
                    sx4Var.setTranslationX(pointF.x);
                    sx4Var.setTranslationY(pointF.y);
                    it6Var.requestLayout();
                    break;
                }
                break;
            case 7:
                mz7 mz7Var = (mz7) obj;
                boolean z = mz7Var.d;
                float f5 = mz7Var.b;
                if (!z ? f > f5 : f < f5) {
                    mz7Var.e = true;
                    mz7Var.c.d();
                    break;
                } else {
                    mz7Var.a = f;
                    mz7Var.g.F1();
                    break;
                }
                break;
            case 8:
                ic8 ic8Var = (ic8) obj;
                float f6 = f / 1000.0f;
                ic8Var.X0 = f6;
                bb8 bb8Var2 = ic8Var.Q0;
                bb8Var2.setAlpha(f6);
                bb8Var2.invalidate();
                ic8Var.y0.invalidate();
                ic8Var.P0.getTypefaceCell().setAlpha(1.0f - ic8Var.X0);
                break;
            case 9:
                ((rt7) obj).A();
                break;
            case 10:
                hi8 hi8Var = (hi8) obj;
                float f7 = f / 100.0f;
                hi8Var.b = f7;
                TextView textView = hi8Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                hi8Var.invalidate();
                break;
            case 11:
                es8 es8Var = (es8) obj;
                es8Var.f0 = f;
                es8Var.h0 = f2;
                es8Var.G();
                break;
            case 12:
                vs8 vs8Var = (vs8) obj;
                int M = vs8Var.e > vs8Var.f ? cm.M(48.0f) : 0;
                k0d k0dVar = vs8Var.s.t3;
                int measuredWidth = (int) (((vs8Var.getMeasuredWidth() - cm.M(16.0f)) - f) - M);
                int measuredHeight = vs8Var.getMeasuredHeight();
                k0dVar.h = measuredWidth;
                k0dVar.i = measuredHeight;
                View view2 = k0dVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                tn3 tn3Var = (tn3) obj;
                tn3Var.H = f / 1000.0f;
                tn3Var.invalidate();
                break;
            case 14:
                ((q7a) obj).k(f);
                break;
            case 15:
                tea teaVar = (tea) obj;
                k0d k0dVar2 = teaVar.r.S;
                int measuredWidth2 = (int) (((teaVar.getMeasuredWidth() - cm.M(16.0f)) - f) - 0.0f);
                int measuredHeight2 = teaVar.getMeasuredHeight();
                k0dVar2.h = measuredWidth2;
                k0dVar2.i = measuredHeight2;
                View view3 = k0dVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 16:
                xva xvaVar = (xva) obj;
                float f8 = f / 1000.0f;
                t3b t3bVar = xvaVar.c;
                t3bVar.setAlpha(f8);
                ch9 ch9Var = xvaVar.b;
                float f9 = 1.0f - f8;
                ch9Var.setAlpha(f9);
                t3bVar.setTranslationX(f9 * (-cm.M(10.0f)));
                ch9Var.setTranslationX(f8 * cm.M(10.0f));
                break;
            case 17:
                zob zobVar = (zob) obj;
                zobVar.g0 = f;
                zobVar.i0 = f2;
                break;
            case 18:
                elc elcVar = (elc) obj;
                elcVar.O = f;
                elcVar.c();
                break;
            case 19:
                led ledVar = (led) obj;
                ledVar.e = f;
                ledVar.setScaleX(f);
                ledVar.setScaleY(f);
                break;
            case 20:
                ffd ffdVar = (ffd) obj;
                ffdVar.f0 = f;
                ffdVar.O0();
                break;
            default:
                ((efd) obj).d.setConversionWobble(f);
                break;
        }
    }
}
