// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class veb extends FrameLayout {
    public final Paint a;
    public final um b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ yeb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public veb(yeb yebVar, Context context, stb stbVar) {
        super(context);
        this.d = yebVar;
        this.c = stbVar;
        this.a = new Paint(1);
        this.b = new um(this, 0L, 350L, k63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0 = wtb.v0(wtb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        yeb yebVar = this.d;
        float max = Math.max(0.0f, yebVar.y0());
        boolean z = max < ((float) pl.m);
        um umVar = this.b;
        float T1 = pl.T1(max, 0.0f, umVar.d(z));
        RectF rectF = pl.P;
        rectF.set(yebVar.s0, T1, getWidth() - yebVar.s0, pl.M(14.0f) + getHeight());
        float M = (1.0f - umVar.c) * pl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        yebVar.m1.setTranslationY(Math.max(pl.M(8.0f) + pl.m, pl.M(14.0f) + T1));
        canvas.save();
        canvas.clipRect(yebVar.s0, pl.M(14.0f) + pl.m, getWidth() - yebVar.s0, getHeight());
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
