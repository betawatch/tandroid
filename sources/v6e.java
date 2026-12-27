// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v6e extends y7b {
    public final s63 b0;
    public final /* synthetic */ y6e c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6e(y6e y6eVar, Context context) {
        super(context);
        this.c0 = y6eVar;
        this.b0 = new s63((byte) 13);
    }

    @Override // y7b, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = an.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), q28.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        c8b.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = an.P;
        rectF.set((getWidth() - M) - an.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
