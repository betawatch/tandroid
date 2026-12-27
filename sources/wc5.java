// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wc5 extends y71 {
    public final RectF p0;
    public boolean q0;
    public float r0;
    public final ch1 s0;

    public wc5(Context context, bqd bqdVar) {
        super(bqdVar, context, true);
        this.p0 = new RectF();
        ch1 ch1Var = new ch1();
        this.s0 = ch1Var;
        ch1Var.n = 1.2f;
        ch1Var.k = false;
        ch1Var.m = 4.0f;
    }

    @Override // y71, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.q0;
        float f = this.r0;
        if (z) {
            float f2 = f + 0.016f;
            this.r0 = f2;
            if (f2 > 3.0f) {
                this.q0 = false;
            }
        } else {
            float f3 = f - 0.016f;
            this.r0 = f3;
            if (f3 < 1.0f) {
                this.q0 = true;
            }
        }
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.p0;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        a19.d().f((-getMeasuredWidth()) * 0.1f * this.r0, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), a19.d().e());
        int measuredWidth2 = getMeasuredWidth();
        ch1 ch1Var = this.s0;
        ch1Var.f = measuredWidth2;
        ch1Var.a(an.M(8.0f), canvas, rectF, null);
        super.onDraw(canvas);
        invalidate();
    }
}
