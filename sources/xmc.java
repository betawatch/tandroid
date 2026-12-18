// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xmc extends h7b {
    public final re3 b0;
    public final /* synthetic */ anc c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xmc(anc ancVar, Context context) {
        super(context);
        this.c0 = ancVar;
        this.b0 = new re3((byte) 12);
    }

    @Override // h7b, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = cm.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), v18.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        l7b.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = cm.P;
        rectF.set((getWidth() - M) - cm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.n(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
