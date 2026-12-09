// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ybc extends io {
    public final Paint s;
    public final fc6 w;
    public final /* synthetic */ acc x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ybc(acc accVar, Context context) {
        super(context, false, false, false);
        this.x = accVar;
        this.s = new Paint(1);
        this.w = new fc6();
    }

    @Override // io, android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (kh6.a0) {
            rectF = bm.P;
            rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = bm.P;
            rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
        }
        dcc dccVar = this.x.n;
        int i = nwb.Ej;
        String[] strArr = dcc.N1;
        int r1 = nwb.r1(0.1175f, nwb.w0(i, dccVar.H0));
        Paint paint = this.s;
        paint.setColor(r1);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        dcc dccVar = this.x.n;
        int action = motionEvent.getAction();
        fc6 fc6Var = this.w;
        if (action != 0) {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1) {
                    performClick();
                }
                fc6Var.e(true);
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        String[] strArr = dcc.N1;
        jc6 jc6Var = new jc6(null, dccVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
        jc6Var.d(nwb.r1(0.1175f, nwb.w0(nwb.Ej, dccVar.H0)));
        yb6 b = jc6Var.b();
        if (kh6.a0) {
            rectF = bm.P;
            rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = bm.P;
            rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
        }
        b.addRect(rectF, Path.Direction.CW);
        fc6Var.a(jc6Var, null);
        invalidate();
        return true;
    }
}
