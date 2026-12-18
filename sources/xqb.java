// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class xqb extends FrameLayout {
    public final Paint a;
    public final hn b;
    public final /* synthetic */ f6c c;
    public final /* synthetic */ arb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xqb(arb arbVar, Context context, f6c f6cVar) {
        super(context);
        this.d = arbVar;
        this.c = f6cVar;
        this.a = new Paint(1);
        this.b = new hn(this, 0L, 350L, i83.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = j6c.u0(j6c.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        arb arbVar = this.d;
        float max = Math.max(0.0f, arbVar.x0());
        boolean z = max < ((float) cm.m);
        hn hnVar = this.b;
        float U1 = cm.U1(max, 0.0f, hnVar.d(z));
        RectF rectF = cm.P;
        rectF.set(arbVar.v0, U1, getWidth() - arbVar.v0, cm.M(14.0f) + getHeight());
        float M = (1.0f - hnVar.c) * cm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        arbVar.p1.setTranslationY(Math.max(cm.M(8.0f) + cm.m, cm.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(arbVar.v0, cm.M(14.0f) + cm.m, getWidth() - arbVar.v0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        arb arbVar = this.d;
        if (y >= arbVar.x0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        arbVar.dismiss();
        return true;
    }
}
