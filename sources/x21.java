// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class x21 extends FrameLayout {
    public final lm a;
    public final lm b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final /* synthetic */ y21 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x21(y21 y21Var, Activity activity) {
        super(activity);
        this.f = y21Var;
        q53 q53Var = q53.h;
        this.a = new lm(320L, this, q53Var);
        this.b = new lm(320L, this, q53Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(gl.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y21 y21Var = this.f;
        float e = this.a.e(false, y21Var.a);
        float d = this.b.d(y21Var.a >= 1.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float O = width - gl.O(13.0f);
        float O2 = height - gl.O(13.0f);
        float O3 = gl.O(13.0f) + width;
        float O4 = gl.O(13.0f) + height;
        RectF rectF = this.d;
        rectF.set(O, O2, O3, O4);
        float currentTimeMillis = ((System.currentTimeMillis() - this.e) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i = 0; i < 4; i++) {
            da4 da4Var = fj2.h;
            da4Var.getInterpolation((currentTimeMillis - (i * 1350)) / 667.0f);
            max += da4Var.getInterpolation((currentTimeMillis - (r8 + 667)) / 667.0f) * 250.0f;
        }
        int p1 = etb.p1((1.0f - d) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(p1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, e) * (-360.0f), false, paint);
        if (e < 1.0f && d < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
