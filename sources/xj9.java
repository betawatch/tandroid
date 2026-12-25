// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xj9 extends yg0 {
    public final /* synthetic */ boolean K;
    public final /* synthetic */ yj9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public xj9(yj9 yj9Var, Context context, int i) {
        super(context);
        this.L = yj9Var;
        this.K = i;
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        yj9 yj9Var = this.L;
        xb2 xb2Var = yj9Var.I;
        wi7 wi7Var = yj9.L;
        if (!this.K) {
            super.onDraw(canvas);
        } else {
            xb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            lpb.h(yj9Var.H, canvas, getImageReceiver(), xb2Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
