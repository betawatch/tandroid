// default package

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y30 implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fz3
    public final void a(a8b a8bVar, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((y40) obj).L1.setBufferedProgress(f / 1000.0f);
                break;
            case 1:
                p51 p51Var = (p51) obj;
                p51Var.p = (int) f;
                p51Var.l();
                break;
            case 2:
                if (Math.abs(f) > ((t41) obj).getWidth()) {
                    a8bVar.d();
                    break;
                }
                break;
            case 3:
                l72 l72Var = (l72) obj;
                l72Var.B0 = f;
                l72Var.B0();
                break;
            case 4:
                zt4 zt4Var = (zt4) obj;
                float f3 = f / 1000.0f;
                qfa qfaVar = zt4Var.a;
                qfaVar.setPivotX(an.M(28.0f));
                qfaVar.setPivotY(an.M(28.0f));
                qfaVar.setScaleX(f3);
                qfaVar.setScaleY(f3);
                qfaVar.setAlpha(lzg.a(f3, 0.0f, 1.0f));
                zt4Var.invalidate();
                break;
            case 5:
                pb6 pb6Var = (pb6) obj;
                float f4 = f / 1000.0f;
                pb6Var.i1 = f4;
                lb8 lb8Var = pb6Var.Z0;
                lb8Var.setAlpha(f4);
                lb8Var.invalidate();
                pb6Var.H0.invalidate();
                pb6Var.Y0.getTypefaceCell().setAlpha(1.0f - pb6Var.i1);
                break;
            case 6:
                ku6 ku6Var = ((vu6) obj).f0;
                if (ku6Var != null) {
                    int i = ku6.J;
                    View view = ku6Var.c;
                    ViewGroup viewGroup = ku6Var.b;
                    PointF pointF = ku6Var.H;
                    tne.b(view, viewGroup, pointF);
                    py4 py4Var = ku6Var.h;
                    py4Var.setTranslationX(pointF.x);
                    py4Var.setTranslationY(pointF.y);
                    ku6Var.requestLayout();
                    break;
                }
                break;
            case 7:
                h08 h08Var = (h08) obj;
                boolean z = h08Var.d;
                float f5 = h08Var.b;
                if (!z ? f > f5 : f < f5) {
                    h08Var.e = true;
                    h08Var.c.d();
                    break;
                } else {
                    h08Var.a = f;
                    h08Var.g.D1();
                    break;
                }
                break;
            case 8:
                sc8 sc8Var = (sc8) obj;
                float f6 = f / 1000.0f;
                sc8Var.Z0 = f6;
                lb8 lb8Var2 = sc8Var.Q0;
                lb8Var2.setAlpha(f6);
                lb8Var2.invalidate();
                sc8Var.y0.invalidate();
                sc8Var.P0.getTypefaceCell().setAlpha(1.0f - sc8Var.Z0);
                break;
            case 9:
                ((lu7) obj).A();
                break;
            case 10:
                ni8 ni8Var = (ni8) obj;
                float f7 = f / 100.0f;
                ni8Var.b = f7;
                TextView textView = ni8Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                ni8Var.invalidate();
                break;
            case 11:
                ns8 ns8Var = (ns8) obj;
                ns8Var.f0 = f;
                ns8Var.h0 = f2;
                ns8Var.G();
                break;
            case 12:
                et8 et8Var = (et8) obj;
                int M = et8Var.e > et8Var.f ? an.M(48.0f) : 0;
                kke kkeVar = et8Var.s.t3;
                int measuredWidth = (int) (((et8Var.getMeasuredWidth() - an.M(16.0f)) - f) - M);
                int measuredHeight = et8Var.getMeasuredHeight();
                kkeVar.h = measuredWidth;
                kkeVar.i = measuredHeight;
                View view2 = kkeVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                qo3 qo3Var = (qo3) obj;
                qo3Var.H = f / 1000.0f;
                qo3Var.invalidate();
                break;
            case 14:
                ((y7a) obj).k(f);
                break;
            case 15:
                cfa cfaVar = (cfa) obj;
                kke kkeVar2 = cfaVar.r.S;
                int measuredWidth2 = (int) (((cfaVar.getMeasuredWidth() - an.M(16.0f)) - f) - 0.0f);
                int measuredHeight2 = cfaVar.getMeasuredHeight();
                kkeVar2.h = measuredWidth2;
                kkeVar2.i = measuredHeight2;
                View view3 = kkeVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 16:
                ewa ewaVar = (ewa) obj;
                float f8 = f / 1000.0f;
                j4b j4bVar = ewaVar.c;
                j4bVar.setAlpha(f8);
                rh9 rh9Var = ewaVar.b;
                float f9 = 1.0f - f8;
                rh9Var.setAlpha(f9);
                j4bVar.setTranslationX(f9 * (-an.M(10.0f)));
                rh9Var.setTranslationX(f8 * an.M(10.0f));
                break;
            case 17:
                rpb rpbVar = (rpb) obj;
                rpbVar.g0 = f;
                rpbVar.i0 = f2;
                break;
            case 18:
                a5e a5eVar = (a5e) obj;
                a5eVar.O = f;
                a5eVar.c();
                break;
            case 19:
                tye tyeVar = (tye) obj;
                tyeVar.e = f;
                tyeVar.setScaleX(f);
                tyeVar.setScaleY(f);
                break;
            case 20:
                nze nzeVar = (nze) obj;
                nzeVar.f0 = f;
                nzeVar.O0();
                break;
            default:
                ((mze) obj).d.setConversionWobble(f);
                break;
        }
    }
}
