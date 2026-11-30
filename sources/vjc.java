// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vjc extends ix {
    private final Path h;
    public final /* synthetic */ xjc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vjc(xjc xjcVar, Context context) {
        super(context);
        this.n = xjcVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ix, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        xjc xjcVar = this.n;
        if (xjcVar.d) {
            rectF = hl.P;
            rectF.set(0.0f, -xjcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = hl.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + xjcVar.N));
        }
        float M = xjcVar.N - hl.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
