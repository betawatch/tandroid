// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class x35 extends o51 {
    public final RectF m0;
    public boolean n0;
    public float o0;
    public final te1 p0;

    public x35(Context context, atb atbVar) {
        super(atbVar, context, true);
        this.m0 = new RectF();
        te1 te1Var = new te1();
        this.p0 = te1Var;
        te1Var.n = 1.2f;
        te1Var.k = false;
        te1Var.m = 4.0f;
    }

    @Override // o51, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.n0;
        float f = this.o0;
        if (z) {
            float f2 = f + 0.016f;
            this.o0 = f2;
            if (f2 > 3.0f) {
                this.n0 = false;
            }
        } else {
            float f3 = f - 0.016f;
            this.o0 = f3;
            if (f3 < 1.0f) {
                this.n0 = true;
            }
        }
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.m0;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        sp8.d().f((-getMeasuredWidth()) * 0.1f * this.o0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), sp8.d().e());
        int measuredWidth2 = getMeasuredWidth();
        te1 te1Var = this.p0;
        te1Var.f = measuredWidth2;
        te1Var.a(gl.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
