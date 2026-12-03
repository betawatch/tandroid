// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z49 extends l49 {
    public final /* synthetic */ b59 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z49(b59 b59Var, Activity activity, int i, y49 y49Var) {
        super(activity, i, y49Var);
        this.N = b59Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        b59 b59Var = this.N;
        float min = Math.min(height, b59Var.w - (getTranslationY() + getTop()));
        q04 q04Var = b59Var.y;
        if (q04Var != null) {
            q04Var.H = min;
        }
        b59Var.L = min;
        if (q04Var != null) {
            q04Var.V = b59Var.s - q04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b59 b59Var = this.N;
        p59 p59Var = b59Var.d;
        if (p59Var == null || (p59Var.m1 <= 0.5f && p59Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            p59 p59Var2 = b59Var.d;
            p59Var2.m1 = 0.0f;
            p59Var2.invalidate();
        }
        return true;
    }
}
