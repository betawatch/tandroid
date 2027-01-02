// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yra extends View {
    public final Paint a;
    public final un b;
    public final un c;
    public float d;
    public float e;

    public yra(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        byte b = 4;
        kqa kqaVar = new kqa(this, b);
        q33 q33Var = q33.h;
        this.b = new un(kqaVar, 420L, q33Var, 0);
        this.c = new un(new kqa(this, b), 420L, q33Var, 0);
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
        int q1 = eve.q1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(q1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (e > 0.0f) {
            paint.setColor(eve.q1(e, -1));
            canvas.drawArc(rectF, 135.0f, f * 270.0f, false, paint);
        }
    }
}
