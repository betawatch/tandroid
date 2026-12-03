// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xs1 extends ij8 {
    @Override // ij8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof md2) {
                md2 md2Var = (md2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, md2Var.getMeasuredHeight() + f3);
                RectF rectF = pl.P;
                rectF.set(f2, max, md2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + md2Var.getPaddingTop());
                md2Var.cc = true;
                md2Var.j1(canvas);
                if (md2Var.J3() && md2Var.getCurrentMessagesGroup() == null) {
                    md2Var.A1(1.0f, canvas, false);
                }
                md2Var.cc = false;
                canvas.restore();
            }
        }
    }
}
