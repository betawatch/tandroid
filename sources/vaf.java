// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vaf extends ysa {
    public final oh2 b0;
    public final /* synthetic */ yaf c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vaf(yaf yafVar, Context context) {
        super(context);
        this.c0 = yafVar;
        this.b0 = new oh2((byte) 20);
    }

    @Override // ysa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = pm.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), ws7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        cta.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = pm.P;
        rectF.set((getWidth() - M) - pm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
