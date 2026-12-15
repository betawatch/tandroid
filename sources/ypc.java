// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ypc extends gy {
    private final Path h;
    public final /* synthetic */ aqc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ypc(aqc aqcVar, Context context) {
        super(context);
        this.n = aqcVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // gy, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        aqc aqcVar = this.n;
        if (aqcVar.d) {
            rectF = bm.P;
            rectF.set(0.0f, -aqcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = bm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + aqcVar.N));
        }
        float M = aqcVar.N - bm.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
