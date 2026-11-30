// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yr1 extends fg8 {
    @Override // fg8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof ec2) {
                ec2 ec2Var = (ec2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, ec2Var.getMeasuredHeight() + f3);
                RectF rectF = gl.P;
                rectF.set(f2, max, ec2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + ec2Var.getPaddingTop());
                ec2Var.Zb = true;
                ec2Var.j1(canvas);
                if (ec2Var.I3() && ec2Var.getCurrentMessagesGroup() == null) {
                    ec2Var.A1(1.0f, canvas, false);
                }
                ec2Var.Zb = false;
                canvas.restore();
            }
        }
    }
}
