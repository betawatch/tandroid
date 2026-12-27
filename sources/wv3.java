// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wv3 extends View {
    public boolean a;
    public final Paint b;
    public final bqd c;

    public wv3(Context context, bqd bqdVar) {
        super(context);
        this.b = new Paint();
        this.c = bqdVar;
        setPadding(0, an.M(8.0f), 0, an.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        bqd bqdVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(fr2.f(0.2f, -16777216, fqd.u0(fqd.dh, bqdVar)));
        } else {
            paint.setColor(fqd.u0(fqd.X6, bqdVar));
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
