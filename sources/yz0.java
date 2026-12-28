// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yz0 extends zr7 {
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ d01 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz0(d01 d01Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = d01Var;
        this.g0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        d01 d01Var = this.h0;
        d01Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        d01Var.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            d01 d01Var = this.h0;
            if (y < d01Var.t0.getBounds().top) {
                d01Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // zr7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        d01 d01Var = this.h0;
        d01Var.p1 = size;
        d01Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(d01Var.p1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
