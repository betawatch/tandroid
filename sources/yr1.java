// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yr1 extends nh8 {
    @Override // nh8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof fc2) {
                fc2 fc2Var = (fc2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, fc2Var.getMeasuredHeight() + f3);
                RectF rectF = hl.P;
                rectF.set(f2, max, fc2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + fc2Var.getPaddingTop());
                fc2Var.Zb = true;
                fc2Var.j1(canvas);
                if (fc2Var.I3() && fc2Var.getCurrentMessagesGroup() == null) {
                    fc2Var.A1(1.0f, canvas, false);
                }
                fc2Var.Zb = false;
                canvas.restore();
            }
        }
    }
}
