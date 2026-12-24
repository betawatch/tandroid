// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yk9 extends yg0 {
    public final /* synthetic */ boolean K;
    public final /* synthetic */ zk9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public yk9(zk9 zk9Var, Context context, int i) {
        super(context);
        this.L = zk9Var;
        this.K = i;
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        zk9 zk9Var = this.L;
        zb2 zb2Var = zk9Var.I;
        kj7 kj7Var = zk9.L;
        if (!this.K) {
            super.onDraw(canvas);
        } else {
            zb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            kqb.h(zk9Var.H, canvas, getImageReceiver(), zb2Var);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.L.I.a(this, motionEvent);
    }
}
