// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w89 extends j89 {
    public final /* synthetic */ y89 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w89(y89 y89Var, Activity activity, int i, v89 v89Var) {
        super(activity, i, v89Var);
        this.N = y89Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        y89 y89Var = this.N;
        float min = Math.min(height, y89Var.w - (getTranslationY() + getTop()));
        o14 o14Var = y89Var.y;
        if (o14Var != null) {
            o14Var.H = min;
        }
        y89Var.L = min;
        if (o14Var != null) {
            o14Var.V = y89Var.s - o14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        y89 y89Var = this.N;
        m99 m99Var = y89Var.d;
        if (m99Var == null || (m99Var.m1 <= 0.5f && m99Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            m99 m99Var2 = y89Var.d;
            m99Var2.m1 = 0.0f;
            m99Var2.invalidate();
        }
        return true;
    }
}
