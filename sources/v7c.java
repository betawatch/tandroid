// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v7c extends nta {
    public final cn3 V;
    public final /* synthetic */ y7c W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7c(y7c y7cVar, Context context) {
        super(context);
        this.W = y7cVar;
        this.V = new cn3((byte) 8);
    }

    @Override // nta, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = hl.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), lq7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        rta.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = hl.P;
        rectF.set((getWidth() - M) - hl.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
