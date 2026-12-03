// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vt9 extends FrameLayout {
    public final Paint a;
    public final pv8 b;
    public final RectF c;
    public final float d;
    public float e;

    public vt9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        pv8 pv8Var = new pv8(this, (byte) 1);
        this.b = pv8Var;
        this.c = new RectF();
        this.d = (ol.M(3.0f) * 0.5f) + ol.M(5.0f);
        a(paint, 0.2f);
        a(pv8Var, 1.0f);
        setWillNotDraw(false);
    }

    public static void a(Paint paint, float f) {
        paint.setColor(-1);
        paint.setAlpha(Math.round(f * 255.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ol.M(3.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float width = getWidth();
        float f = this.d;
        RectF rectF = this.c;
        rectF.set(f, f, width - f, getHeight() - f);
        canvas.drawOval(rectF, this.a);
        canvas.drawArc(rectF, -90.0f, this.e * 360.0f, false, this.b);
    }

    public Paint getPaint() {
        return this.b;
    }

    public void setProgress(float f) {
        float max = Math.max(0.0f, Math.min(1.0f, f));
        if (this.e == max) {
            return;
        }
        this.e = max;
        invalidate();
    }
}
