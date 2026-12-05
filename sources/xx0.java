// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xx0 extends View {
    public final Paint a;
    public float b;
    public int c;
    public int d;
    public final RectF e;
    public final vpc f;
    public final int h;
    public int n;
    public int r;

    public xx0(Context context, vpc vpcVar, int i) {
        super(context);
        this.a = new Paint(1);
        this.e = new RectF();
        this.n = -1;
        this.r = -1;
        this.f = vpcVar;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        pl.M(5.0f);
        int i = this.n;
        Paint paint = this.a;
        if (i >= 0) {
            paint.setColor((lvb.w0(null, i, false) & 16777215) | (-1275068416));
        } else {
            paint.setColor(lvb.B0().o() ? -11184811 : -4473925);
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
                rectF.set(pl.M(11.0f) * i2, 0.0f, pl.M(5.0f) + r5, pl.M(5.0f));
                canvas.drawRoundRect(rectF, pl.M(2.5f), pl.M(2.5f), paint);
            }
            i2++;
        }
        int i4 = this.r;
        if (i4 >= 0) {
            paint.setColor(lvb.w0(null, i4, false));
        } else {
            paint.setColor(-14509328);
        }
        int M = pl.M(11.0f) * this.d;
        if (this.b == 0.0f) {
            rectF.set(M, 0.0f, pl.M(5.0f) + M, pl.M(5.0f));
        } else if (this.c >= this.d) {
            rectF.set(M, 0.0f, (pl.M(11.0f) * this.b) + pl.M(5.0f) + M, pl.M(5.0f));
        } else {
            rectF.set(wx6.B(1.0f, this.b, pl.M(11.0f), M), 0.0f, pl.M(5.0f) + M, pl.M(5.0f));
        }
        canvas.drawRoundRect(rectF, pl.M(2.5f), pl.M(2.5f), paint);
    }

    public void setCurrentPage(int i) {
        this.d = i;
        invalidate();
    }
}
