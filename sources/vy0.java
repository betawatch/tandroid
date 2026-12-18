// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vy0 extends View {
    public final Paint a;
    public float b;
    public int c;
    public int d;
    public final RectF e;
    public final z2d f;
    public final int h;
    public int n;
    public int r;

    public vy0(Context context, z2d z2dVar, int i) {
        super(context);
        this.a = new Paint(1);
        this.e = new RectF();
        this.n = -1;
        this.r = -1;
        this.f = z2dVar;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        cm.M(5.0f);
        int i = this.n;
        Paint paint = this.a;
        if (i >= 0) {
            paint.setColor((j6c.v0(null, i, false) & 16777215) | (-1275068416));
        } else {
            paint.setColor(j6c.A0().o() ? -11184811 : -4473925);
        }
        this.d = this.f.getCurrentItem();
        int i2 = 0;
        while (true) {
            int i3 = this.h;
            rectF = this.e;
            if (i2 >= i3) {
                break;
            }
            if (i2 != this.d) {
                rectF.set(cm.M(11.0f) * i2, 0.0f, cm.M(5.0f) + r5, cm.M(5.0f));
                canvas.drawRoundRect(rectF, cm.M(2.5f), cm.M(2.5f), paint);
            }
            i2++;
        }
        int i4 = this.r;
        if (i4 >= 0) {
            paint.setColor(j6c.v0(null, i4, false));
        } else {
            paint.setColor(-14509328);
        }
        int M = cm.M(11.0f) * this.d;
        if (this.b == 0.0f) {
            rectF.set(M, 0.0f, cm.M(5.0f) + M, cm.M(5.0f));
        } else if (this.c >= this.d) {
            rectF.set(M, 0.0f, (cm.M(11.0f) * this.b) + cm.M(5.0f) + M, cm.M(5.0f));
        } else {
            rectF.set(le9.e(1.0f, this.b, cm.M(11.0f), M), 0.0f, cm.M(5.0f) + M, cm.M(5.0f));
        }
        canvas.drawRoundRect(rectF, cm.M(2.5f), cm.M(2.5f), paint);
    }

    public void setCurrentPage(int i) {
        this.d = i;
        invalidate();
    }
}
