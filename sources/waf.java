// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class waf extends coa {
    public final qg2 b0;
    public final /* synthetic */ zaf c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public waf(zaf zafVar, Context context) {
        super(context);
        this.c0 = zafVar;
        this.b0 = new qg2((byte) 21);
    }

    @Override // coa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int M = pm.M(8.0f) + this.c0.d.getWidth();
        canvas.saveLayerAlpha(getScrollX(), 0.0f, (getWidth() + getScrollX()) - M, getHeight(), jq7.d4, 31);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        goa.a(canvas, getLayout());
        canvas.restore();
        RectF rectF = pm.P;
        rectF.set((getWidth() - M) - pm.M(24.0f), 0.0f, getWidth() - M, getHeight());
        this.b0.l(canvas, rectF, 2, 1.0f);
        canvas.restore();
    }
}
