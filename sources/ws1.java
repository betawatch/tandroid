// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ws1 extends hj8 {
    @Override // hj8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof ld2) {
                ld2 ld2Var = (ld2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, ld2Var.getMeasuredHeight() + f3);
                RectF rectF = ol.P;
                rectF.set(f2, max, ld2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + ld2Var.getPaddingTop());
                ld2Var.cc = true;
                ld2Var.j1(canvas);
                if (ld2Var.J3() && ld2Var.getCurrentMessagesGroup() == null) {
                    ld2Var.A1(1.0f, canvas, false);
                }
                ld2Var.cc = false;
                canvas.restore();
            }
        }
    }
}
