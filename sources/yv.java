// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yv extends View {
    public final RectF a;

    public yv(Activity activity) {
        super(activity);
        this.a = new RectF();
        setImportantForAccessibility(2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() / 3;
        float M = nm.M(10.0f);
        RectF rectF = this.a;
        rectF.set(measuredWidth, nm.M(8.0f), measuredWidth << 1, M);
        canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), l.w1);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(18.0f));
    }
}
