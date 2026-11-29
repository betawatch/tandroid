// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class zbb extends FrameLayout {
    public final Paint a;
    public final mn b;
    public final /* synthetic */ wqb c;
    public final /* synthetic */ ccb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zbb(ccb ccbVar, Context context, wqb wqbVar) {
        super(context);
        this.d = ccbVar;
        this.c = wqbVar;
        this.a = new Paint(1);
        this.b = new mn(this, 0L, 350L, r53.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0 = brb.v0(brb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        ccb ccbVar = this.d;
        float max = Math.max(0.0f, ccbVar.E0());
        boolean z = max < ((float) hm.m);
        mn mnVar = this.b;
        float R1 = hm.R1(max, 0.0f, mnVar.d(z));
        RectF rectF = hm.P;
        rectF.set(ccbVar.u0, R1, getWidth() - ccbVar.u0, hm.L(14.0f) + getHeight());
        float L = (1.0f - mnVar.c) * hm.L(14.0f);
        canvas.drawRoundRect(rectF, L, L, paint);
        ccbVar.q1.setTranslationY(Math.max(hm.L(8.0f) + hm.m, hm.L(14.0f) + R1));
        canvas.save();
        canvas.clipRect(ccbVar.u0, hm.L(14.0f) + hm.m, getWidth() - ccbVar.u0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        ccb ccbVar = this.d;
        if (y >= ccbVar.E0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        ccbVar.dismiss();
        return true;
    }
}
