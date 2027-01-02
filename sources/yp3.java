// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yp3 extends View {
    public boolean a;
    public final Paint b;
    public final ave c;

    public yp3(Context context, ave aveVar) {
        super(context);
        this.b = new Paint();
        this.c = aveVar;
        setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        ave aveVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(im2.f(0.2f, -16777216, eve.u0(eve.dh, aveVar)));
        } else {
            paint.setColor(eve.u0(eve.X6, aveVar));
        }
        canvas.drawLine(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop(), paint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), getPaddingBottom() + getPaddingTop() + 1);
    }

    public void setForceDarkTheme(boolean z) {
        this.a = z;
    }
}
