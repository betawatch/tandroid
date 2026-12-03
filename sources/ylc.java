// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ylc extends ux {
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

    @Override // ux, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        amc amcVar = this.n;
        if (amcVar.d) {
            rectF = ol.P;
            rectF.set(0.0f, -amcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = ol.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + amcVar.N));
        }
        float M = amcVar.N - ol.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
