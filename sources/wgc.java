// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wgc extends j1b {
    public final ue3 V;
    public final /* synthetic */ zgc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wgc(zgc zgcVar, Context context) {
        super(context);
        this.W = zgcVar;
        this.V = new ue3((byte) 9);
    }

    @Override // j1b, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = bm.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), xw7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        n1b.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = bm.P;
        rectF.set((getWidth() - M) - bm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.q(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
