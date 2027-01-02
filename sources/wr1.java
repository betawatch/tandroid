// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wr1 extends sg8 {
    @Override // sg8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof nb2) {
                nb2 nb2Var = (nb2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, nb2Var.getMeasuredHeight() + f3);
                RectF rectF = pm.P;
                rectF.set(f2, max, nb2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + nb2Var.getPaddingTop());
                nb2Var.zc = true;
                nb2Var.l1(canvas);
                if (nb2Var.c4() && nb2Var.getCurrentMessagesGroup() == null) {
                    nb2Var.D1(1.0f, canvas, false);
                }
                nb2Var.zc = false;
                canvas.restore();
            }
        }
    }
}
