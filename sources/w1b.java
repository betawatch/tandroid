// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w1b extends View {
    public final Paint a;
    public final fn b;
    public final fn c;
    public float d;
    public float e;

    public w1b(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        jia jiaVar = new jia(this, (byte) 21);
        r63 r63Var = r63.h;
        this.b = new fn(jiaVar, 420L, r63Var, 0);
        this.c = new fn(new jia(this, (byte) 21), 420L, r63Var, 0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float e = this.b.e(false, this.d);
        float d = this.c.d(this.d > 0.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = this.e;
        RectF rectF = am.P;
        rectF.set(width - f, height - f, width + f, height + f);
        int r1 = jwb.r1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(r1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(jwb.r1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
