// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v9c extends lva {
    public final oo3 V;
    public final /* synthetic */ y9c W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9c(y9c y9cVar, Context context) {
        super(context);
        this.W = y9cVar;
        this.V = new oo3((byte) 8);
    }

    @Override // lva, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = pl.M(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), es7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        pva.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = pl.P;
        rectF.set((getWidth() - M) - pl.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
