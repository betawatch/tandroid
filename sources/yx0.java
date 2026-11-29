// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yx0 extends View {
    public final Paint a;
    public float b;
    public int c;
    public int d;
    public final RectF e;
    public final hlc f;
    public final int h;
    public int n;
    public int r;

    public yx0(Context context, hlc hlcVar, int i) {
        super(context);
        this.a = new Paint(1);
        this.e = new RectF();
        this.n = -1;
        this.r = -1;
        this.f = hlcVar;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        hm.L(5.0f);
        int i = this.n;
        Paint paint = this.a;
        if (i >= 0) {
            paint.setColor((brb.w0(null, i, false) & 16777215) | (-1275068416));
        } else {
            paint.setColor(brb.B0().o() ? -11184811 : -4473925);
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
                rectF.set(hm.L(11.0f) * i2, 0.0f, hm.L(5.0f) + r5, hm.L(5.0f));
                canvas.drawRoundRect(rectF, hm.L(2.5f), hm.L(2.5f), paint);
            }
            i2++;
        }
        int i4 = this.r;
        if (i4 >= 0) {
            paint.setColor(brb.w0(null, i4, false));
        } else {
            paint.setColor(-14509328);
        }
        int L = hm.L(11.0f) * this.d;
        if (this.b == 0.0f) {
            rectF.set(L, 0.0f, hm.L(5.0f) + L, hm.L(5.0f));
        } else if (this.c >= this.d) {
            rectF.set(L, 0.0f, (hm.L(11.0f) * this.b) + hm.L(5.0f) + L, hm.L(5.0f));
        } else {
            rectF.set(ow6.B(1.0f, this.b, hm.L(11.0f), L), 0.0f, hm.L(5.0f) + L, hm.L(5.0f));
        }
        canvas.drawRoundRect(rectF, hm.L(2.5f), hm.L(2.5f), paint);
    }

    public void setCurrentPage(int i) {
        this.d = i;
        invalidate();
    }
}
