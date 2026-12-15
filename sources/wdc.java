// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wdc extends jo {
    public final Paint s;
    public final fd6 w;
    public final /* synthetic */ ydc x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wdc(ydc ydcVar, Context context) {
        super(context, false, false, false);
        this.x = ydcVar;
        this.s = new Paint(1);
        this.w = new fd6();
    }

    @Override // jo, android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (ki6.a0) {
            rectF = bm.P;
            rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = bm.P;
            rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
        }
        bec becVar = this.x.n;
        int i = gyb.yj;
        String[] strArr = bec.N1;
        int p1 = gyb.p1(0.1175f, gyb.u0(i, becVar.H0));
        Paint paint = this.s;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        bec becVar = this.x.n;
        int action = motionEvent.getAction();
        fd6 fd6Var = this.w;
        if (action != 0) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1) {
                    performClick();
                }
                fd6Var.e(true);
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        String[] strArr = bec.N1;
        jd6 jd6Var = new jd6(null, becVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
        jd6Var.d(gyb.p1(0.1175f, gyb.u0(gyb.yj, becVar.H0)));
        yc6 b = jd6Var.b();
        if (ki6.a0) {
            rectF = bm.P;
            rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = bm.P;
            rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
        }
        b.addRect(rectF, Path.Direction.CW);
        fd6Var.a(jd6Var, null);
        invalidate();
        return true;
    }
}
