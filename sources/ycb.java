// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ycb extends FrameLayout {
    public final Paint a;
    public final mm b;
    public final /* synthetic */ trb c;
    public final /* synthetic */ bdb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ycb(bdb bdbVar, Context context, trb trbVar) {
        super(context);
        this.d = bdbVar;
        this.c = trbVar;
        this.a = new Paint(1);
        this.b = new mm(this, 0L, 350L, v43.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0 = xrb.v0(xrb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        bdb bdbVar = this.d;
        float max = Math.max(0.0f, bdbVar.E0());
        boolean z = max < ((float) hl.m);
        mm mmVar = this.b;
        float S1 = hl.S1(max, 0.0f, mmVar.d(z));
        RectF rectF = hl.P;
        rectF.set(bdbVar.u0, S1, getWidth() - bdbVar.u0, hl.M(14.0f) + getHeight());
        float M = (1.0f - mmVar.c) * hl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        bdbVar.q1.setTranslationY(Math.max(hl.M(8.0f) + hl.m, hl.M(14.0f) + S1));
        canvas.save();
        canvas.clipRect(bdbVar.u0, hl.M(14.0f) + hl.m, getWidth() - bdbVar.u0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        bdb bdbVar = this.d;
        if (y >= bdbVar.E0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        bdbVar.dismiss();
        return true;
    }
}
