// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xd4 extends od6 {
    public final ule P;
    public final int Q;
    public boolean R;
    public LinearGradient S;
    public int T;
    public Paint U;
    public final Matrix V;
    public float W;

    public xd4(int i, ule uleVar, Context context) {
        super(context, uleVar);
        this.V = new Matrix();
        this.P = uleVar;
        this.Q = i;
        ane.X(this, i, uleVar);
        setIncludeFontPadding(false);
        setGravity(8388627);
        setDisablePaddingsOffset(true);
    }

    public final void f() {
        int f;
        float f2 = this.W;
        ule uleVar = this.P;
        int i = this.Q;
        if (f2 <= 0.0f) {
            f = yle.u0(i, uleVar);
        } else {
            f = so2.f(this.W, yle.u0(i, uleVar), yle.u0(yle.D6, uleVar));
        }
        if (getCurrentTextColor() == f) {
            return;
        }
        setTextColor(f);
    }

    @Override // od6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W > 0.0f) {
            f();
        }
        if (!this.R) {
            super.onDraw(canvas);
            return;
        }
        int i = this.Q;
        ule uleVar = this.P;
        int u0 = yle.u0(i, uleVar);
        if (this.S == null || this.T != u0) {
            this.T = u0;
            this.S = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{u0, so2.f(0.75f, u0, yle.u0(yle.X5, uleVar)), u0}, (float[]) null, Shader.TileMode.CLAMP);
        }
        float max = Math.max(1, getWidth());
        float M = nm.M(48.0f);
        float min = Math.min(1.0f, (SystemClock.uptimeMillis() % 1700) / 1100.0f);
        Matrix matrix = this.V;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(mob.g(max, M, min, -M), 0.0f);
        this.S.setLocalMatrix(matrix);
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        this.U.setShader(this.S);
        int scrollX = getScrollX();
        float f = scrollX;
        float scrollY = getScrollY();
        canvas.saveLayer(f, scrollY, getWidth() + scrollX, getHeight() + r1, null);
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(f, scrollY);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        canvas.restore();
        canvas.restore();
        postInvalidateOnAnimation();
    }

    @Override // od6, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if ((getVisibility() != 0 || getAlpha() < 0.5f) && motionEvent.getAction() == 0) {
            return false;
        }
        if (motionEvent.getAction() == 0 && b((int) motionEvent.getX(), (int) motionEvent.getY()) != null && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }
}
