// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y6c extends osa {
    public final wn3 V;
    public final /* synthetic */ b7c W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6c(b7c b7cVar, Context context) {
        super(context);
        this.W = b7cVar;
        this.V = new wn3((byte) 8);
    }

    @Override // osa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int L = hm.L(8.0f) + this.W.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - L, getHeight(), op7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        ssa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = hm.P;
        rectF.set((getWidth() - L) - hm.L(24.0f), 0.0f, getWidth() - L, getHeight());
        this.V.r(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
