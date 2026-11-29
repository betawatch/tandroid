// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yic extends jy {
    private final Path h;
    public final /* synthetic */ ajc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yic(ajc ajcVar, Context context) {
        super(context);
        this.n = ajcVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // jy, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        ajc ajcVar = this.n;
        if (ajcVar.d) {
            rectF = hm.P;
            rectF.set(0.0f, -ajcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = hm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + ajcVar.N));
        }
        float L = ajcVar.N - hm.L(3.0f);
        this.h.addRoundRect(rectF, L, L, Path.Direction.CW);
    }
}
