// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn3 implements jv5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yn3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // jv5
    public final void a(zyb zybVar, RectF rectF) {
        byte b = this.a;
        zybVar.b = true;
    }

    @Override // jv5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                gq3 gq3Var = (gq3) eVar;
                zp3 zp3Var = (zp3) frameLayout;
                PointF pointF = (PointF) obj;
                np3 np3Var = gq3Var.G0;
                int i = 0;
                int alpha = np3Var != null ? (int) (np3Var.getAlpha() * 255.0f) : 0;
                fq3[] fq3VarArr = gq3Var.i0;
                int length = fq3VarArr.length;
                while (i < length) {
                    fq3 fq3Var = fq3VarArr[i];
                    if (fq3Var != null && fq3Var.getVisibility() == 0 && fq3Var.getAlpha() > 0.0f) {
                        float A3 = gq3Var.A3();
                        if (fq3Var.J != null && A3 > 0.0f) {
                            if (!c6d.b(fq3Var.a, zp3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                fq3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            cq3 cq3Var = fq3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            vn0.b(cq3Var, canvas2, rectF2, cq3Var, zp3Var, 255 - alpha);
                            i++;
                            canvas = canvas2;
                            rectF = rectF2;
                        }
                    }
                    canvas2 = canvas;
                    rectF2 = rectF;
                    i++;
                    canvas = canvas2;
                    rectF = rectF2;
                }
                Canvas canvas3 = canvas;
                RectF rectF3 = rectF;
                np3 np3Var2 = gq3Var.G0;
                if (np3Var2 != null && np3Var2.getVisibility() == 0 && gq3Var.G0.getAlpha() > 0.0f) {
                    np3 np3Var3 = gq3Var.G0;
                    vn0.b(np3Var3, canvas3, rectF3, np3Var3, zp3Var, alpha);
                    break;
                }
                break;
            default:
                llb llbVar = (llb) eVar;
                gf gfVar = (gf) obj;
                mkb mkbVar = llbVar.W;
                if (mkbVar != null) {
                    vn0.a(mkbVar, canvas, rectF, mkbVar, frameLayout);
                }
                xj1 xj1Var = llbVar.m0;
                if (xj1Var != null) {
                    uo9 uo9Var = xj1Var.J;
                    vn0.a(uo9Var, canvas, rectF, uo9Var, frameLayout);
                }
                pm1 pm1Var = llbVar.n0;
                if (pm1Var != null && pm1Var.getParent() == llbVar.l0 && llbVar.n0.getVisibility() == 0) {
                    llbVar.n0.d(canvas, rectF, gfVar);
                    break;
                }
                break;
        }
    }
}
