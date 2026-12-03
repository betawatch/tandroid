// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wx0 extends View {
    public final Paint a;
    public float b;
    public int c;
    public int d;
    public final RectF e;
    public final goc f;
    public final int h;
    public int n;
    public int r;

    public wx0(Context context, goc gocVar, int i) {
        super(context);
        this.a = new Paint(1);
        this.e = new RectF();
        this.n = -1;
        this.r = -1;
        this.f = gocVar;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        ol.M(5.0f);
        int i = this.n;
        Paint paint = this.a;
        if (i >= 0) {
            paint.setColor((xtb.w0(null, i, false) & 16777215) | (-1275068416));
        } else {
            paint.setColor(xtb.B0().o() ? -11184811 : -4473925);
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
                rectF.set(ol.M(11.0f) * i2, 0.0f, ol.M(5.0f) + r5, ol.M(5.0f));
                canvas.drawRoundRect(rectF, ol.M(2.5f), ol.M(2.5f), paint);
            }
            i2++;
        }
        int i4 = this.r;
        if (i4 >= 0) {
            paint.setColor(xtb.w0(null, i4, false));
        } else {
            paint.setColor(-14509328);
        }
        int M = ol.M(11.0f) * this.d;
        if (this.b == 0.0f) {
            rectF.set(M, 0.0f, ol.M(5.0f) + M, ol.M(5.0f));
        } else if (this.c >= this.d) {
            rectF.set(M, 0.0f, (ol.M(11.0f) * this.b) + ol.M(5.0f) + M, ol.M(5.0f));
        } else {
            rectF.set(ny6.B(1.0f, this.b, ol.M(11.0f), M), 0.0f, ol.M(5.0f) + M, ol.M(5.0f));
        }
        canvas.drawRoundRect(rectF, ol.M(2.5f), ol.M(2.5f), paint);
    }

    public void setCurrentPage(int i) {
        this.d = i;
        invalidate();
    }
}
