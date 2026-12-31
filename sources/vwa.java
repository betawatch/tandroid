// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vwa extends View {
    public final Paint a;
    public final un b;
    public final un c;
    public float d;
    public float e;

    public vwa(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        byte b = 5;
        jva jvaVar = new jva(this, b);
        t43 t43Var = t43.h;
        this.b = new un(jvaVar, 420L, t43Var, 0);
        this.c = new un(new jva(this, b), 420L, t43Var, 0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.b.f(false, this.d);
        float e = this.c.e(this.d > 0.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f2 = this.e;
        RectF rectF = pm.P;
        rectF.set(width - f2, height - f2, width + f2, height + f2);
        int q1 = ave.q1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(q1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (e > 0.0f) {
            paint.setColor(ave.q1(e, -1));
            canvas.drawArc(rectF, 135.0f, f * 270.0f, false, paint);
        }
    }
}
