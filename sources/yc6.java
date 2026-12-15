// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class yc6 extends sva {
    public final ad6 O0;
    public final Paint P0;
    public ed6 Q0;

    public yc6(Context context) {
        super(context);
        this.O0 = new ad6(this);
        this.P0 = new Paint(1);
    }

    private int getLinkColor() {
        return hp2.o(getTextColor(), (int) (Color.alpha(getTextColor()) * 0.1175f));
    }

    @Override // sva, android.view.View
    public void onDraw(Canvas canvas) {
        if (isClickable()) {
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight());
            int linkColor = getLinkColor();
            Paint paint = this.P0;
            paint.setColor(linkColor);
            canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        }
        super.onDraw(canvas);
        if (isClickable() && this.O0.g(canvas)) {
            invalidate();
        }
    }

    @Override // sva, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        ad6 ad6Var = this.O0;
        if (ad6Var != null) {
            if (motionEvent.getAction() == 0) {
                ed6 ed6Var = new ed6(null, null, motionEvent.getX(), motionEvent.getY(), 0);
                ed6Var.d(getLinkColor());
                this.Q0 = ed6Var;
                ad6Var.a(ed6Var, null);
                tc6 b = this.Q0.b();
                b.e(null, 0, 0.0f, 0.0f);
                b.addRect(0.0f, 0.0f, getPaddingRight() + getTextWidth() + getPaddingLeft(), getHeight(), Path.Direction.CW);
                bm.g3(new x76(this, ed6Var, (byte) 7), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                ad6Var.e(true);
                if (this.Q0 != null) {
                    performClick();
                }
                this.Q0 = null;
                return true;
            }
            if (motionEvent.getAction() == 3) {
                ad6Var.e(true);
                this.Q0 = null;
                return true;
            }
        }
        return this.Q0 != null || super.onTouchEvent(motionEvent);
    }
}
