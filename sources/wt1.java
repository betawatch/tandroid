// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wt1 extends qt8 {
    @Override // qt8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof bf2) {
                bf2 bf2Var = (bf2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, bf2Var.getMeasuredHeight() + f3);
                RectF rectF = cm.P;
                rectF.set(f2, max, bf2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + bf2Var.getPaddingTop());
                bf2Var.lc = true;
                bf2Var.i1(canvas);
                if (bf2Var.P3() && bf2Var.getCurrentMessagesGroup() == null) {
                    bf2Var.z1(1.0f, canvas, false);
                }
                bf2Var.lc = false;
                canvas.restore();
            }
        }
    }
}
