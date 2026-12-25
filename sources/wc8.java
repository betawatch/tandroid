// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wc8 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public float a0;
    public float b0;
    public final t71 c0;
    public boolean d0;

    public wc8(xc8 xc8Var, Context context) {
        super(context, xc8Var.m1);
        this.c0 = new t71(this);
        this.d0 = true;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float a = this.c0.a(0.05f);
        if (a < 1.0f) {
            canvas.save();
            canvas.scale(a, a, this.a0, this.b0);
        }
        super.dispatchDraw(canvas);
        if (a < 1.0f) {
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        t71 t71Var = this.c0;
        if (action == 0) {
            this.a0 = motionEvent.getX();
            this.b0 = motionEvent.getY();
            t71Var.c(this.d0);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            t71Var.c(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
