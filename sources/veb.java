// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class veb extends FrameLayout {
    public final Paint a;
    public final tm b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ yeb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public veb(yeb yebVar, Context context, stb stbVar) {
        super(context);
        this.d = yebVar;
        this.c = stbVar;
        this.a = new Paint(1);
        this.b = new tm(this, 0L, 350L, j63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0 = xtb.v0(xtb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        yeb yebVar = this.d;
        float max = Math.max(0.0f, yebVar.y0());
        boolean z = max < ((float) ol.m);
        tm tmVar = this.b;
        float S1 = ol.S1(max, 0.0f, tmVar.d(z));
        RectF rectF = ol.P;
        rectF.set(yebVar.s0, S1, getWidth() - yebVar.s0, ol.M(14.0f) + getHeight());
        float M = (1.0f - tmVar.c) * ol.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        yebVar.m1.setTranslationY(Math.max(ol.M(8.0f) + ol.m, ol.M(14.0f) + S1));
        canvas.save();
        canvas.clipRect(yebVar.s0, ol.M(14.0f) + ol.m, getWidth() - yebVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        yeb yebVar = this.d;
        if (y >= yebVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        yebVar.dismiss();
        return true;
    }
}
