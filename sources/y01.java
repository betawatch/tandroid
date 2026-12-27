// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y01 extends ry7 {
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ e11 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y01(e11 e11Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = e11Var;
        this.g0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        e11 e11Var = this.h0;
        e11Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        e11Var.M0(canvas, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            e11 e11Var = this.h0;
            if (y < e11Var.t0.getBounds().top) {
                e11Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // ry7, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        e11 e11Var = this.h0;
        e11Var.p1 = size;
        e11Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(e11Var.p1, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
