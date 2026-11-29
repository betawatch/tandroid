// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ws1 extends og8 {
    @Override // og8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof bd2) {
                bd2 bd2Var = (bd2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, bd2Var.getMeasuredHeight() + f3);
                RectF rectF = hm.P;
                rectF.set(f2, max, bd2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + bd2Var.getPaddingTop());
                bd2Var.Zb = true;
                bd2Var.j1(canvas);
                if (bd2Var.I3() && bd2Var.getCurrentMessagesGroup() == null) {
                    bd2Var.A1(1.0f, canvas, false);
                }
                bd2Var.Zb = false;
                canvas.restore();
            }
        }
    }
}
