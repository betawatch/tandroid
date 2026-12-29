// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z99 extends m99 {
    public final /* synthetic */ ba9 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z99(ba9 ba9Var, Activity activity, int i, y99 y99Var) {
        super(activity, i, y99Var);
        this.Q = ba9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        ba9 ba9Var = this.Q;
        float min = Math.min(height, ba9Var.w - (getTranslationY() + getTop()));
        h24 h24Var = ba9Var.y;
        if (h24Var != null) {
            h24Var.K = min;
        }
        ba9Var.O = min;
        if (h24Var != null) {
            h24Var.b0 = ba9Var.s - h24Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ba9 ba9Var = this.Q;
        pa9 pa9Var = ba9Var.d;
        if (pa9Var == null || (pa9Var.p1 <= 0.5f && pa9Var.o1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            pa9 pa9Var2 = ba9Var.d;
            pa9Var2.p1 = 0.0f;
            pa9Var2.invalidate();
        }
        return true;
    }
}
