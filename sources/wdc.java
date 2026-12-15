// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wdc extends hza {
    public final jp3 V;
    public final /* synthetic */ zdc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wdc(zdc zdcVar, Context context) {
        super(context);
        this.W = zdcVar;
        this.V = new jp3((byte) 8);
    }

    @Override // hza, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = bm.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), ov7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        lza.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = bm.P;
        rectF.set((getWidth() - M) - bm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.q(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
