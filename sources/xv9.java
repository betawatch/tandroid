// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xv9 extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ dw9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv9(dw9 dw9Var, Context context) {
        super(context);
        this.d = dw9Var;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = eve.q1(0.15f, eve.u0(eve.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(q1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = b69.T;
        b69.h(rectF, pm.P, path);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            dw9 dw9Var = this.d;
            if (i5 >= dw9Var.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, dw9Var.getChildAt(i5).getLeft());
                i6 = Math.max(i6, dw9Var.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
