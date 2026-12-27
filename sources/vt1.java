// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vt1 extends zn1 {
    public final /* synthetic */ rx1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt1(rx1 rx1Var, krd krdVar, Context context) {
        super(krdVar, context, false);
        this.B0 = rx1Var;
    }

    @Override // zn1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        rx1 rx1Var = this.B0;
        if (rx1Var.a9 == null) {
            float y = ((rx1Var.E0.getY() + rx1Var.Y9) - getY()) - an.M(4.0f);
            aVar = ((e) rx1Var).actionBar;
            if (aVar.getVisibility() == 0 || rx1Var.Ma != null) {
                y -= a.getCurrentActionBarHeight() / 2.0f;
            }
            if (y <= 0.0f) {
                super.onDraw(canvas);
            } else if (y < getMeasuredHeight()) {
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), getMeasuredHeight());
                super.onDraw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        rx1 rx1Var = this.B0;
        aVar = ((e) rx1Var).actionBar;
        if (aVar.D() || rx1Var.m8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // zn1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        rx1 rx1Var = this.B0;
        aVar = ((e) rx1Var).actionBar;
        if (aVar.D() || rx1Var.m8()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
