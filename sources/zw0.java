// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zw0 extends View {
    public final Paint a;
    public float b;
    public int c;
    public int d;
    public final RectF e;
    public final emc f;
    public final int h;
    public int n;
    public int r;

    public zw0(Context context, emc emcVar, int i) {
        super(context);
        this.a = new Paint(1);
        this.e = new RectF();
        this.n = -1;
        this.r = -1;
        this.f = emcVar;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        hl.M(5.0f);
        int i = this.n;
        Paint paint = this.a;
        if (i >= 0) {
            paint.setColor((xrb.w0(null, i, false) & 16777215) | (-1275068416));
        } else {
            paint.setColor(xrb.B0().o() ? -11184811 : -4473925);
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
                rectF.set(hl.M(11.0f) * i2, 0.0f, hl.M(5.0f) + r5, hl.M(5.0f));
                canvas.drawRoundRect(rectF, hl.M(2.5f), hl.M(2.5f), paint);
            }
            i2++;
        }
        int i4 = this.r;
        if (i4 >= 0) {
            paint.setColor(xrb.w0(null, i4, false));
        } else {
            paint.setColor(-14509328);
        }
        int M = hl.M(11.0f) * this.d;
        if (this.b == 0.0f) {
            rectF.set(M, 0.0f, hl.M(5.0f) + M, hl.M(5.0f));
        } else if (this.c >= this.d) {
            rectF.set(M, 0.0f, (hl.M(11.0f) * this.b) + hl.M(5.0f) + M, hl.M(5.0f));
        } else {
            rectF.set(uv6.B(1.0f, this.b, hl.M(11.0f), M), 0.0f, hl.M(5.0f) + M, hl.M(5.0f));
        }
        canvas.drawRoundRect(rectF, hl.M(2.5f), hl.M(2.5f), paint);
    }

    public void setCurrentPage(int i) {
        this.d = i;
        invalidate();
    }
}
