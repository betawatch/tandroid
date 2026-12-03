// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ylc extends vx {
    private final Path h;
    public final /* synthetic */ amc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylc(amc amcVar, Context context) {
        super(context);
        this.n = amcVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // vx, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        amc amcVar = this.n;
        if (amcVar.d) {
            rectF = pl.P;
            rectF.set(0.0f, -amcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = pl.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + amcVar.N));
        }
        float M = amcVar.N - pl.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
